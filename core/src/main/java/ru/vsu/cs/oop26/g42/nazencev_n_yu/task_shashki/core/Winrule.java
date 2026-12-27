package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;

public interface Winrule {

    void setUp(Field f);

    List<Move> getMoves(Field f, Color color);

    void makeMove(Field f, Move move);

    boolean isWin(Field f, Color color);

    boolean isDraw();
}
