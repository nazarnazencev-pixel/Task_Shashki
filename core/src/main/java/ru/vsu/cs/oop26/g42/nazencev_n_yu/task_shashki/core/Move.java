package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;
import java.util.stream.Collectors;


public record Move(List<Position> path, List<Position> captured) {
    public Move {
        path = List.copyOf(path);
        captured = List.copyOf(captured);
    }

    public Position from() {
        return path.get(0);
    }

    public Position to() {
        return path.get(path.size() - 1);
    }

    @Override
    public String toString() {
        String separator = captured.isEmpty() ? "-" : ":";
        return path.stream().map(Move::cell).collect(Collectors.joining(separator));
    }

    private static String cell(Position p) {
        return "" + (char) ('a' + p.col()) + (p.row() + 1);
    }
}
