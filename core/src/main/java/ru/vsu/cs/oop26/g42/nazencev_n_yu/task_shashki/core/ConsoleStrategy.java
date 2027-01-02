package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleStrategy implements PlayerStrategy {

    public static final PlayerStrategyFactory FACTORY = new PlayerStrategyFactory() {
        @Override
        public PlayerStrategy create() {
            return new ConsoleStrategy();
        }

        @Override
        public String getName() {
            return "Konsolnaya strategiya";
        }
    };

    private static final Scanner scanner = new Scanner(System.in);

    private final Winrule rule = new InClassicWinRule();

    public static String readLine() {
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }

    @Override
    public Position[] makeTurn(NEField field, Figure figure) {
        List<Move> moves = rule.getMoves(field, figure.getColor());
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

    private List<Move> findMoves(List<Move> moves, String input) {
        String text = input.toLowerCase().replaceAll("[\\s:-]+", " ");
        List<Move> exact = new ArrayList<>();
        List<Move> byEnds = new ArrayList<>();
        for (Move move : moves) {
            if (move.toString().replaceAll("[:-]", " ").equals(text)) {
                exact.add(move);
            }
            if ((move.from() + " " + move.to()).equals(text)) {
                byEnds.add(move);
            }
        }
        return exact.isEmpty() ? byEnds : exact;
    }
}
