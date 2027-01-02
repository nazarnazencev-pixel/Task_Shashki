package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public interface NEField {
    enum Sign{
        MINE, OPPONENT, EMPTY
    }

    int getWidth();

    int getHeight();

    Figure getFigure(int r, int c);


    default boolean isMine (int r, int c){
        return Sign.MINE.equals(getFigure(r,c));
    }

    default boolean isOpponent (int r, int c){
        return Sign.OPPONENT.equals(getFigure(r,c));
    }

    default boolean isEmpty (int r, int c){
        return Sign.EMPTY.equals(getFigure(r,c));
    }

    default boolean isInside(int r, int c) {
        return r >= 0 && r < getHeight() && c >= 0 && c < getWidth();
    }


}
