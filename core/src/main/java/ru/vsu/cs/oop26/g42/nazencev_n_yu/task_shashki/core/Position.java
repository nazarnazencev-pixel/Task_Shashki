package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Position {
    private final int row;

    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int row() {
        return row;
    }

    public int col() {
        return col;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Position)) {
            return false;
        }
        Position p = (Position) other;
        return row == p.row && col == p.col;
    }

    @Override
    public int hashCode() {
        return 31 * row + col;
    }

    @Override
    public String toString() {
        return "" + (char) ('a' + col) + (row + 1);
    }
}
