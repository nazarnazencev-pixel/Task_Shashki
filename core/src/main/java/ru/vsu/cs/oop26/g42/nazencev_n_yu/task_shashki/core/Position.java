package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Position {
    private int row;

    private int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
