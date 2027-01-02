package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class PrintUtils {

    public static void printField(NEField f) {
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
                Figure figure = f.getFigure(r, c);

                char symbol;
                if (figure != null) {
                    symbol = figure.symbol();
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
