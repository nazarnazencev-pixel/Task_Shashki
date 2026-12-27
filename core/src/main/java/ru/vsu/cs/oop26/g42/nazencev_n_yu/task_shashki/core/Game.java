package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.*;

public class Game {

    private static final int SIZE = 8;
    private static final int ROWS_OF_PIECES = 3;
    private static final int[][] DIRECTIONS = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    private final Field field;

    private final Winrule wr;

    private final List<Player> players;

    private int steps = 0;

    public Game(Field field, Winrule wr, Player p1, Player p2) {
        this.field = field;
        this.wr = wr;
        players = List.of(p1, p2);
        setUp();
    }

    public Player getCurrentPlayer() {
        return players.get(steps % 2);
    }

    public List<Move> getMoves() {
        return getMoves(getCurrentPlayer().getColor());
    }

    public Move nextStep(Position[] path) {
        if (isEndGame()) {
            throw new IllegalStateException("Игра уже закончена");
        }
        Move move = getMoves().stream()
                .filter(m -> isSamePath(m.path(), path))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Недопустимый ход"));
        makeMove(move);
        steps++;
        return move;
    }

    public boolean isEndGame() {
        return getWinner() != null;
    }

    public Player getWinner() {
        Player previous = players.get((steps + 1) % 2);
        return wr.isWin(getMoves()) ? previous : null;
    }

    public void printField() {
        PrintUtils.printField(field);
    }

    private void setUp() {
        if (field.getWidth() != SIZE || field.getHeight() != SIZE) {
            throw new IllegalArgumentException("Для русских шашек нужна доска 8x8");
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Piece figure = null;
                if (isDark(r, c) && r < ROWS_OF_PIECES) {
                    figure = new Piece(Color.WHITE);
                } else if (isDark(r, c) && r >= SIZE - ROWS_OF_PIECES) {
                    figure = new Piece(Color.BLACK);
                }
                field.setFigure(r, c, figure);
            }
        }
    }

    private List<Move> getMoves(Color color) {
        List<Move> captures = new ArrayList<>();
        List<Move> quiet = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Piece figure = field.getFigure(r, c);
                if (figure == null || figure.color() != color) {
                    continue;
                }
                Position from = new Position(r, c);
                captures.addAll(findCaptures(field, from, from, color, figure.king(),
                        List.of(from), List.of()));
                addQuietMoves(field, from, figure, quiet);
            }
        }
        return captures.isEmpty() ? quiet : captures;
    }

    private void makeMove(Move move) {
        Piece figure = field.getFigure(move.from().row(), move.from().col());
        Color color = figure.color();

        field.setFigure(move.from().row(), move.from().col(), null);
        for (Position p : move.captured()) {
            field.setFigure(p.row(), p.col(), null);
        }
        if (move.path().stream().anyMatch(p -> p.row() == lastRow(color))) {
            figure = figure.promote();
        }
        field.setFigure(move.to().row(), move.to().col(), figure);
    }

    private void addQuietMoves(Field f, Position from, Piece figure, List<Move> result) {
        for (int[] d : DIRECTIONS) {
            if (!figure.canMoveQuietly(d[0])) {
                continue;
            }
            int r = from.row() + d[0];
            int c = from.col() + d[1];
            for (int step = 0; step < figure.range() && isInside(r, c) && f.getFigure(r, c) == null; step++) {
                result.add(new Move(List.of(from, new Position(r, c)), List.of()));
                r += d[0];
                c += d[1];
            }
        }
    }


    private List<Move> findCaptures(Field f, Position start, Position current, Color color, boolean king, List<Position> path, List<Position> captured) {
        List<Move> result = new ArrayList<>();
        for (int[] d : DIRECTIONS) {
            int r = current.row() + d[0];
            int c = current.col() + d[1];
            while (king && isFree(f, start, r, c)) {
                r += d[0];
                c += d[1];
            }
            if (!isInside(r, c)) {
                continue;
            }
            Position victim = new Position(r, c);
            Piece target = f.getFigure(r, c);
            if (target == null || target.color() == color
                    || isSame(victim, start) || contains(captured, victim)) {
                continue;
            }

            List<Move> continued = new ArrayList<>();
            List<Move> finished = new ArrayList<>();
            r += d[0];
            c += d[1];
            while (isFree(f, start, r, c)) {
                Position landing = new Position(r, c);
                List<Position> newPath = append(path, landing);
                List<Position> newCaptured = append(captured, victim);
                boolean nowKing = king || r == lastRow(color);
                List<Move> next = findCaptures(f, start, landing, color, nowKing, newPath, newCaptured);
                if (next.isEmpty()) {
                    finished.add(new Move(newPath, newCaptured));
                } else {
                    continued.addAll(next);
                }
                if (!king) {
                    break;
                }
                r += d[0];
                c += d[1];
            }
            result.addAll(continued.isEmpty() ? finished : continued);
        }
        return result;
    }

    private static boolean isSame(Position a, Position b) {
        return a.row() == b.row() && a.col() == b.col();
    }

    private static boolean contains(List<Position> list, Position p) {
        return list.stream().anyMatch(x -> isSame(x, p));
    }

    private static boolean isSamePath(List<Position> a, Position[] b) {
        if (a.size() != b.length) {
            return false;
        }
        for (int i = 0; i < b.length; i++) {
            if (!isSame(a.get(i), b[i])) {
                return false;
            }
        }
        return true;
    }

    private static List<Position> append(List<Position> list, Position p) {
        List<Position> copy = new ArrayList<>(list);
        copy.add(p);
        return copy;
    }

    private static boolean isFree(Field f, Position start, int r, int c) {
        return isInside(r, c)
                && (f.getFigure(r, c) == null || (r == start.row() && c == start.col()));
    }

    private static boolean isInside(int r, int c) {
        return r >= 0 && r < SIZE && c >= 0 && c < SIZE;
    }

    private static boolean isDark(int r, int c) {
        return (r + c) % 2 == 0;
    }

    private static int lastRow(Color color) {
        return color == Color.WHITE ? SIZE - 1 : 0;
    }
}
