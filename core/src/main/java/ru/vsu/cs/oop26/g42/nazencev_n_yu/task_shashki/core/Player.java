package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Player {
    private final String name;
    private final int color;

    private final PlayerStrategy strategy;

    private boolean alwaysWhite;

    public Player(String name, int color, PlayerStrategy strategy) {
        this.name = name;
        this.color = color;
        this.strategy = strategy;
    }

    public int getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public PlayerStrategy getStrategy() {
        return strategy;
    }

    public boolean isAlwaysWhite() {
        return alwaysWhite;
    }

    public void setAlwaysWhite(boolean alwaysWhite) {
        this.alwaysWhite = alwaysWhite;
    }
}
