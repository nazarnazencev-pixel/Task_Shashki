package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public record Piece(Color color, boolean king) {

    public Piece(Color color) {
        this(color, false);
    }

    public Piece promote() {
        return new Piece(color, true);
    }

    public boolean canMoveQuietly(int rowDirection) {
        return king || rowDirection == color.forward();
    }


    public int range() {
        return king ? 7 : 1;
    }

    public char symbol() {
        char c = color == Color.WHITE ? 'w' : 'b';
        return king ? Character.toUpperCase(c) : c;
    }
}
