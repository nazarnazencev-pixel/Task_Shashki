package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.*;

public class InClassicWinRule implements Winrule {

    private static final int SIZE = 8;
    private static final int ROWS_OF_PIECES = 3;
    private static final int KING_MOVES_LIMIT = 30;
    private static final int[][] DIRECTIONS = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    private final Map<String, Integer> history = new HashMap<>();
    private int quietKingMoves;
    private boolean repeated;

    @Override
    public void setUp(Field f) {
        if (f.getWidth() != SIZE || f.getHeight() != SIZE) {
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
                f.setFigure(r, c, figure);
            }
        }
        history.clear();
        quietKingMoves = 0;
        repeated = false;
        remember(f, Color.WHITE);
    }

    @Override
    public List<Move> getMoves(Field f, Color color) {
        List<Move> captures = new ArrayList<>();
        List<Move> quiet = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Piece figure = f.getFigure(r, c);
                if (figure == null || figure.color() != color) {
                    continue;
                }
                Position from = new Position(r, c);
                captures.addAll(findCaptures(f, from, from, color, figure.king(),
                        List.of(from), List.of()));
                addQuietMoves(f, from, figure, quiet);
            }
        }
        return captures.isEmpty() ? quiet : captures;
    }

    @Override
    public void makeMove(Field f, Move move) {
        Piece figure = f.getFigure(move.from().row(), move.from().col());
        Color color = figure.color();
        boolean wasKing = figure.king();

        f.setFigure(move.from().row(), move.from().col(), null);
        for (Position p : move.captured()) {
            f.setFigure(p.row(), p.col(), null);
        }
        if (move.path().stream().anyMatch(p -> p.row() == lastRow(color))) {
            figure = figure.promote();
        }
        f.setFigure(move.to().row(), move.to().col(), figure);

        if (wasKing && move.captured().isEmpty()) {
            quietKingMoves++;
        } else {
            quietKingMoves = 0;
            history.clear();
        }
        remember(f, color.opponent());
    }

    @Override
    public boolean isWin(Field f, Color color) {
        return getMoves(f, color.opponent()).isEmpty();
    }

    @Override
    public boolean isDraw() {
        return repeated || quietKingMoves >= KING_MOVES_LIMIT;
    }

    private void remember(Field f, Color colorToMove) {
        StringBuilder key = new StringBuilder().append(colorToMove);
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Piece piece = f.getFigure(r, c);
                key.append(piece == null ? '.' : piece.symbol());
            }
        }
        if (history.merge(key.toString(), 1, Integer::sum) >= 3) {
            repeated = true;
        }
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
                    || victim.equals(start) || captured.contains(victim)) {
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
