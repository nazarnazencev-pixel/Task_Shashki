package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.Random;
import static com.sun.beans.introspect.PropertyInfo.Name.bound;


public class RandomStrategy implements PlayerStrategy{

    public static final PlayerStrategyFactory FACTORY = new PlayerStrategyFactory() {
        @Override
        public PlayerStrategy create() {
            return null;
        }

        @Override
        public String getName(){
            return null;
        }
    }

    private static final Random rnd = new Random();

    @Override
    public Position makeTurn() {
        @Override
        public Position makeTurn(Field field, ) {
            int n = rnd.nextInt(bound: field.getWidth() * field.getHeight());
            while (true) {
                for (int r = 0; r < field.getHeight(); r++) {
                    for (int c = 0; c < field.getWidth(); c++) {
                        if (field.getSign(r, c) == 0) {
                            if (n <= 0) {
                                return new Position(r, c);
                            }
                            n--;
                        }
                    }
                }
            }
        }
    }
}
