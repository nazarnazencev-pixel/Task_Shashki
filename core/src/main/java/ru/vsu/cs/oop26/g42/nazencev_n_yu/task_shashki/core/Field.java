package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Field implements NEField {
    private final Figure[][] board;

    public Field(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Поле такого размера не может сущестовать");
        }
        board = new Figure[size][size];
    }

    public void setFigure(int r, int c, Figure figure) {
        checkPos(r, c);
        board[r][c] = figure;
    }

    public Figure getFigure(int r, int c) {
        checkPos(r, c);
        return board[r][c];
    }

    public boolean isInside(int r, int c) {
        return r >= 0 && r < getHeight() && c >= 0 && c < getWidth();
    }

    private void checkPos(int r, int c) {
        if (!isInside(r, c)) {
            throw new IndexOutOfBoundsException("Данное поле вне зоны доски");
        }
    }

    public int getWidth() {
        return board[0].length;
    }


    public int getHeight() {
        return board.length;
    }
}
