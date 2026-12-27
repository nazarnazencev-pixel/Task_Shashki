package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;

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
    public Position[] makeTurn(List<Move> moves) {
        while (true) {
            System.out.print("Vash xod: ");
            String input = readLine();
            if (input == null || input.equalsIgnoreCase("vixod") || input.equalsIgnoreCase("exit")) {
                return null;
            }
            if (input.equalsIgnoreCase("xodi") || input.equalsIgnoreCase("help")) {
                System.out.println("Xodi: " + moves);
                continue;
            }
            List<Move> found = findMoves(moves, input);
            if (found.size() == 1) {
                return found.get(0).path().toArray(new Position[0]);
            }
            if (found.isEmpty()) {
                System.out.println("Nelzya xodi tak: " + moves);
            } else {
                System.out.println("Vvedite ves put: " + found);
            }
        }
    }
}
