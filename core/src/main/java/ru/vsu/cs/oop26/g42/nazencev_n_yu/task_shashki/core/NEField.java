package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public interface NEField {
    int getWidth();

    int getHeight();

    Figure getFigure(int r, int c);

    default void setFigure(int r, int c, Figure figure) {
        throw new UnsupportedOperationException("Стратегия не может менять поле");
    }

    default int getMyColor() {
        throw new UnsupportedOperationException("У этого поля нет своего игрока");
    }

    default boolean isMine (int r, int c){
        Figure figure = getFigure(r,c);
        return figure != null && figure.getColor() == getMyColor();
    }

    default boolean isOpponent (int r, int c){
        Figure figure = getFigure(r,c);
        return figure != null && figure.getColor() != getMyColor();
    }

    default boolean isEmpty (int r, int c){
        return getFigure(r,c) == null;
    }

    default int getForward(int color){
        return color == Figure.WHITE ? 1 : -1;
    }

    default boolean isInside(int r, int c) {
        return r >= 0 && r < getHeight() && c >= 0 && c < getWidth();
    }


}