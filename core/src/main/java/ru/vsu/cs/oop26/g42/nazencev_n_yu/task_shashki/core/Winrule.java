package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;

public interface Winrule {

    void setUp(Field f);

    List<Move> getMoves(Field f, int color);

    void makeMove(Field f, Move move);

    boolean isWin(Field f, int color);

    boolean isDraw(Field f, int color);
}
