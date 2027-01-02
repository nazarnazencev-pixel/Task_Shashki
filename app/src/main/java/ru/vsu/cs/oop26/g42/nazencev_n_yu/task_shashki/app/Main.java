package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.app;

import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PlayerStrategyFactory[] factories = new PlayerStrategyFactory[]{
                ConsoleStrategy.FACTORY,
                RandomStrategy.FACTORY
        };

        Player white = createPlayer("Player 1", Figure.WHITE, factories);
        if (white == null) {
            return;
        }
        Player black = createPlayer("Player 2", Figure.BLACK, factories);
        if (black == null) {
            return;
        }

        List<Player> players = new ArrayList<>();
        players.add(white);
        players.add(black);

        Game game = new Game(new Field(8), players);

        System.out.println("w, b - shashki; W, B - damki.");
        System.out.println("Xod: c3-d4, Vzyatie: c3:e5. Command: xodi, vixod.");

        while (!game.gameOver()) {
            game.printField();
            Player player = game.getCurrentPlayer();
            String color = game.getShownColor(player) == Figure.WHITE ? "White" : "Black";
            System.out.println("Xodit " + player.getName() + " (" + color + ")");

            Move move = game.nextStep();
            if (move == null) {
                System.out.println("Game is prervana");
                return;
            }
            System.out.println("Sdelan xod: " + game.viewMove(move));
        }

        game.printField();
        Player winner = game.getWinner();
        if (winner == null) {
            System.out.println("Game over, no one win");
        } else {
            System.out.println("Game Over, the winner is - " + winner.getName());
        }
    }

    private static Player createPlayer(String defaultName, int color, PlayerStrategyFactory[] factories) {
        System.out.print("Name " + defaultName + ": - ");
        String name = ConsoleStrategy.readLine();
        if (name == null) {
            return null;
        }

        for (int i = 0; i < factories.length; i++) {
            System.out.println((i + 1) + " - " + factories[i].getName());
        }
        while (true) {
            System.out.print("Strategiya: ");
            String input = ConsoleStrategy.readLine();
            if (input == null) {
                return null;
            }
            for (int i = 0; i < factories.length; i++) {
                if (input.equals(String.valueOf(i + 1))) {
                    Player player = new Player(name.isEmpty() ? defaultName : name, color, factories[i].create());
                    if (factories[i] == ConsoleStrategy.FACTORY) {
                        System.out.print("Vsegda igrat belymi? (da/net): ");
                        String answer = ConsoleStrategy.readLine();
                        if (answer == null) {
                            return null;
                        }
                        player.setAlwaysWhite(answer.equalsIgnoreCase("da"));
                    }
                    return player;
                }
            }
            System.out.println("Vvedite nomer strategii");
        }
    }
}
