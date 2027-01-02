package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;
import java.util.Random;

public class RandomStrategy implements PlayerStrategy {

    public static final PlayerStrategyFactory FACTORY = new PlayerStrategyFactory() {
        @Override
        public PlayerStrategy create() {
            return new RandomStrategy();
        }

        @Override
        public String getName() {
            return "Sluchainaya strategiya";
        }
    };

    private static final Random rnd = new Random();

    private final Winrule rule = new InClassicWinRule();

    @Override
    public Position[] makeTurn(NEField field, Figure figure) {
        List<Move> moves = rule.getMoves(field, figure.getColor());
        if (moves.isEmpty()) {
            return null;
        }
        return moves.get(rnd.nextInt(moves.size())).path().toArray(new Position[0]);
    }
}
