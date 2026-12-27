package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.List;

public class Game {

    private final Field field;

    private final Winrule wr;

    private final List<Player> players;

    private int steps = 0;

    public Game(Field field, Winrule wr, Player p1, Player p2) {
        this.field = field;
        this.wr = wr;
        players = List.of(p1, p2);
        wr.setUp(field);
    }

    public Player getCurrentPlayer() {
        return players.get(steps % 2);
    }

    public List<Move> getMoves() {
        return wr.getMoves(field, getCurrentPlayer().getColor());
    }

    public void nextStep(Move move) {
        if (isEndGame()) {
            throw new IllegalStateException("Игра уже закончена");
        }
        if (!getMoves().contains(move)) {
            throw new IllegalArgumentException("Недопустимый ход: " + move);
        }
        wr.makeMove(field, move);
        steps++;
    }

    public boolean isEndGame() {
        return getWinner() != null || wr.isDraw();
    }

    public Player getWinner() {
        Player previous = players.get((steps + 1) % 2);
        return wr.isWin(field, previous.getColor()) ? previous : null;
    }
}
