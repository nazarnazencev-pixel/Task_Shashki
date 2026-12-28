package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.ArrayList;
import java.util.List;

public class Move {
    private final List<Position> path;
    private final List<Position> captured;

    public Move(List<Position> path, List<Position> captured) {
        this.path = new ArrayList<>(path);
        this.captured = new ArrayList<>(captured);
    }

    public List<Position> path() {
        return new ArrayList<>(path);
    }

    public List<Position> captured() {
        return new ArrayList<>(captured);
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
        StringBuilder text = new StringBuilder(from().toString());
        for (int i = 1; i < path.size(); i++) {
            text.append(separator).append(path.get(i));
        }
        return text.toString();
    }
}
