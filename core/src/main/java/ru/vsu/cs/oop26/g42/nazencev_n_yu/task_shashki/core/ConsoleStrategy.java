package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class ConsoleStrategy implements PlayerStrategy{

    public static final PlayerStrategyFactory FACTORY = new PlayerStrategyFactory() {
        @Override
        public PlayerStrategy create() {
            return null;
        }

        @Override
        public String getName(){
            return null;
        }
    };

    @Override
    public Position makeTurn() {
        return null;
    }
}
