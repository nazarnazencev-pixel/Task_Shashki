package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Player {
    private String name;
    private int figure;

    public Player(String name, int figure) {
        this.name = name;
        this.figure = figure;
    }

    public int getFigure() {
        return figure;
    }

    public String getName() {
        return new String(name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public Player(int figure) {
        this.figure = figure;
    }
}
