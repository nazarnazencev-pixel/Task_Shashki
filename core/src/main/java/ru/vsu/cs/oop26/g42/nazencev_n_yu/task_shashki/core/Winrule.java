package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;

public interface Winrule {

    void setUp(NEField f);

    List<Move> getMoves(NEField f, int color);

    void makeMove(NEField f, Move move);

    boolean isWin(NEField f, int color);

    boolean isDraw(NEField f, int color);
}
