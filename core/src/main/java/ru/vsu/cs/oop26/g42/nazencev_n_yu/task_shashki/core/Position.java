package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public record Position(int row, int col) {
    @Override
    public String toString() {
        return "" + (char) ('a' + col) + (row + 1);
    }
}
