package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public enum Color {
    WHITE, BLACK;

    public Color opponent() {
        return this == WHITE ? BLACK : WHITE;
    }

    public int forward() {
        return this == WHITE ? 1 : -1;
    }
}
