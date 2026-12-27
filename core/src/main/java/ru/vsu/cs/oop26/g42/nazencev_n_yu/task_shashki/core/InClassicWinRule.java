package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;

public class InClassicWinRule implements Winrule {

    @Override
    public boolean isWin(List<Move> opponentMoves) {
        return opponentMoves.isEmpty();
    }
}
