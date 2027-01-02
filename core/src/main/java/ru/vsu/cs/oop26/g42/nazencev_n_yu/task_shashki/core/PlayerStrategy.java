package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public interface PlayerStrategy {

    Position[] makeTurn(NEField field, Figure figure);
}
