package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class RandomPlayerStrategyFactory implements PlayerStrategyFactory{

    @Override
    public PlayerStrategy create() {
        return new RandomStrategy();
    }

    @Override
    public String getName(){
        return "Случайная стратегия";
    }
}
