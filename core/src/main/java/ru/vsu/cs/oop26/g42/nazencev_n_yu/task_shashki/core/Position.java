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
}
