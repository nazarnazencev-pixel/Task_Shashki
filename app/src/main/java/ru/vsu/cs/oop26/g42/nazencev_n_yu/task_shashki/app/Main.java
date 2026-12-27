package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.app;

import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Color;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Field;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Game;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.InClassicWinRule;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Move;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Piece;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Player;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name White Player: - ");
        String name = readLine(scanner);
        if (name == null) {
            return;
        }
        Player p1 = new Player(name.isEmpty() ? "White" : name,     Color.WHITE);
        System.out.print("Name Black Player: - ");
        name = readLine(scanner);
        if (name == null) {
            return;
        }
        Player p2 = new Player(name.isEmpty() ? "Black" : name, Color.BLACK);

        Field f = new Field(8);
        Game g = new Game(f, new InClassicWinRule(), p1, p2);

        System.out.println("w, b - shashki; W, B - damki.");
        System.out.println("Xod: c3-d4, Vzyatie: c3:e5. Command: xods, vixods.");

        while (!g.isEndGame()) {
            printBoard(f);
            Player player = g.getCurrentPlayer();
            String color = player.getColor() == Color.WHITE ? "White" : "Black";
            System.out.print("xod  " + player.getName() + " (" + color + "): ");

            String input = readLine(scanner);
            if (input == null || input.equalsIgnoreCase("vixod") || input.equalsIgnoreCase("exit")) {
                System.out.println("Game is prervana");
                return;
            }
            List<Move> moves = g.getMoves();
            if (input.equalsIgnoreCase("pridumanie xodi") || input.equalsIgnoreCase("help")) {
                System.out.println("Xodi: " + moves);
                continue;
            }
            List<Move> found = findMoves(moves, input);
            if (found.size() == 1) {
                g.nextStep(found.get(0));
            } else if (found.isEmpty()) {
                System.out.println("Nelzya xodi tak: " + moves);
            } else {
                System.out.println("Ves put: " + found);
            }
        }

        printBoard(f);
        Player winner = g.getWinner();
        if (winner == null) {
            System.out.println("Game over, no one win");
        } else {
            System.out.println("Game Over, the winner is - " + winner.getName());
        }
    }

    private static List<Move> findMoves(List<Move> moves, String input) {
        String text = input.toLowerCase().replaceAll("[\\s:-]+", " ");
        List<Move> exact = moves.stream()
                .filter(m -> m.toString().replaceAll("[:-]", " ").equals(text))
                .toList();
        if (!exact.isEmpty()) {
            return exact;
        }
        return moves.stream()
                .filter(m -> (m.from() + " " + m.to()).equals(text))
                .toList();
    }

    private static String readLine(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }


    private static void printBoard(Field f) {
        int width = f.getWidth();
        int height = f.getHeight();

        System.out.println();
        System.out.print("    ");

        for (int c = 0; c < width; c++) {
            System.out.print((char) ('a' + c) + "   ");
        }

        System.out.println();

        System.out.print("  +");
        for (int c = 0; c < width; c++) {
            System.out.print("---+");
        }
        System.out.println();

        for (int r = height - 1; r >= 0; r--) {
            System.out.print((r + 1) + " |");

            for (int c = 0; c < width; c++) {
                Piece piece = f.getFigure(r, c);

                char symbol;
                if (piece != null) {
                    symbol = piece.symbol();
                } else {
                    symbol = (r + c) % 2 == 0 ? '.' : ' ';
                }

                System.out.print(" " + symbol + " |");
            }

            System.out.println(" " + (r + 1));

            System.out.print("  +");
            for (int c = 0; c < width; c++) {
                System.out.print("---+");
            }
            System.out.println();
        }

        System.out.print("    ");
        for (int c = 0; c < width; c++) {
            System.out.print((char) ('a' + c) + "   ");
        }

        System.out.println("\n");
    }

}
