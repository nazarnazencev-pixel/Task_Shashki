package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Player {
    private final String name;
    private final Color color;

    private final PlayerStrategy strategy;

    public Player(String name, Color color, PlayerStrategy strategy) {
        this.name = name;
        this.color = color;
        this.strategy = strategy;
    }

    public Color getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public PlayerStrategy getStrategy() {
        return strategy;
    }
}
