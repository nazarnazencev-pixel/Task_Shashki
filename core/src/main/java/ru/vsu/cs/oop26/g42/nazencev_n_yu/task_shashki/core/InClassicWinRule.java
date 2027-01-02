package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.ArrayList;
import java.util.List;

public class InClassicWinRule implements Winrule {

    private static final int SIZE = 8;
    private static final int ROWS_OF_FIGURES = 3;
    private static final int[][] DIRECTIONS = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    @Override
    public void setUp(NEField f) {
        if (f.getWidth() != SIZE || f.getHeight() != SIZE) {
            throw new IllegalArgumentException("Для шашек нужна доска 8x8");
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Figure figure = null;
                boolean dark = (r + c) % 2 == 0;
                if (dark && r < ROWS_OF_FIGURES) {
                    figure = new Figure(Figure.WHITE);
                } else if (dark && r >= SIZE - ROWS_OF_FIGURES) {
                    figure = new Figure(Figure.BLACK);
                }
                f.setFigure(r, c, figure);
            }
        }
    }

    @Override
    public List<Move> getMoves(NEField f, int color) {
        List<Move> captures = new ArrayList<>();
        List<Move> quiet = new ArrayList<>();
        for (int r = 0; r < f.getHeight(); r++) {
            for (int c = 0; c < f.getWidth(); c++) {
                Figure figure = f.getFigure(r, c);
                if (figure == null || figure.getColor() != color) {
                    continue;
                }
                Position from = new Position(r, c);
                List<Position> path = new ArrayList<>();
                path.add(from);
                captures.addAll(findCaptures(f, from, from, color, figure.isKing(),
                        path, new ArrayList<>()));
                addQuietMoves(f, from, figure, quiet);
            }
        }
        return captures.isEmpty() ? quiet : captures;
    }

    @Override
    public void makeMove(NEField f, Move move) {
        Figure figure = f.getFigure(move.from().row(), move.from().col());

        f.setFigure(move.from().row(), move.from().col(), null);
        for (Position p : move.captured()) {
            f.setFigure(p.row(), p.col(), null);
        }
        for (Position p : move.path()) {
            if (p.row() == lastRow(f, figure.getColor())) {
                figure.makeKing();
            }
        }
        f.setFigure(move.to().row(), move.to().col(), figure);
    }

    @Override
    public boolean isWin(NEField f, int color) {
        for (int r = 0; r < f.getHeight(); r++) {
            for (int c = 0; c < f.getWidth(); c++) {
                Figure figure = f.getFigure(r, c);
                if (figure != null && figure.getColor() != color) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isDraw(NEField f, int color) {
        return !isWin(f, Figure.WHITE) && !isWin(f, Figure.BLACK) && getMoves(f, color).isEmpty();
    }

    private void addQuietMoves(NEField f, Position from, Figure figure, List<Move> result) {
        for (int[] d : DIRECTIONS) {
            if (!figure.isKing() && d[0] != f.getForward(figure.getColor())) {
                continue;
            }
            int r = from.row() + d[0];
            int c = from.col() + d[1];
            while (f.isInside(r, c) && f.getFigure(r, c) == null) {
                List<Position> path = new ArrayList<>();
                path.add(from);
                path.add(new Position(r, c));
                result.add(new Move(path, new ArrayList<>()));
                if (!figure.isKing()) {
                    break;
                }
                r += d[0];
                c += d[1];
            }
        }
    }

    private List<Move> findCaptures(NEField f, Position start, Position current, int color, boolean king,
                                    List<Position> path, List<Position> captured) {
        List<Move> result = new ArrayList<>();
        for (int[] d : DIRECTIONS) {
            int r = current.row() + d[0];
            int c = current.col() + d[1];
            while (king && isFree(f, start, r, c)) {
                r += d[0];
                c += d[1];
            }
            if (!f.isInside(r, c)) {
                continue;
            }
            Position victim = new Position(r, c);
            Figure target = f.getFigure(r, c);
            if (target == null || target.getColor() == color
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
                boolean nowKing = king || r == lastRow(f, color);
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

    private static boolean isFree(NEField f, Position start, int r, int c) {
        return f.isInside(r, c)
                && (f.getFigure(r, c) == null || (r == start.row() && c == start.col()));
    }

    private static int lastRow(NEField f, int color) {
        return f.getForward(color) > 0 ? f.getHeight() - 1 : 0;
    }
}
