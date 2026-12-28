package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Figure {
    public static final int WHITE = 1;
    public static final int BLACK = 2;

    private final int color;
    private boolean king;

    public Figure(int color) {
        if (color != WHITE && color != BLACK) {
            throw new IllegalArgumentException("Цвет должен быть 1 (белый) или 2 (черный)");
        }
        this.color = color;
    }

    public int getColor() {
        return color;
    }

    public boolean isKing() {
        return king;
    }

    public void makeKing() {
        king = true;
    }

    public char symbol() {
        char c = color == WHITE ? 'w' : 'b';
        return king ? Character.toUpperCase(c) : c;
    }
}
