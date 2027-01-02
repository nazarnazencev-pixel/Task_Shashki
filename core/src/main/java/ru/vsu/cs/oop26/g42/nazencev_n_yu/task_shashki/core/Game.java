package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Game {

    private final NEField field;
    private final List<Player> players;
    private final Winrule rule = new InClassicWinRule();

    private int steps = 0;

    public Game(NEField field, List<Player> players) {
        if (players.size() != 2
                || players.get(0).getColor() != Figure.WHITE
                || players.get(1).getColor() != Figure.BLACK) {
            throw new IllegalArgumentException("Нужны два игрока: сначала белый, потом черный");
        }
        this.field = field;
        this.players = new ArrayList<>(players);
        rule.setUp(field);
    }

    private static class FieldWrapper implements NEField{

        private final Field field;

        private final Figure figure;

        public FieldWrapper(Field field, Figure figure) {
            this.field = field;
            this.figure = figure;
        }

        @Override
        public int getWidth() {
            return field.getWidth();
        }

        @Override
        public int getHeight() {
            return field.getHeight();
        }

        @Override
        public Figure getFigure(int r, int c) {
            if(!field.isInside(r,c) ){
                return null;
            }
           Figure s = field.getFigure(r, c);
           if (s == figure){
               return Sign.MINE;
           }else if (s == 0){
               return Sign.EMPTY;
           }
           else {
               return Sign.OPPONENT;
           }
        }
    }

    public Player getCurrentPlayer() {
        return players.get(steps % 2);
    }

    public Move nextStep() {
        if (gameOver()) {
            throw new IllegalStateException("Игра уже закончена");
        }
        Player player = getCurrentPlayer();
        Position[] path = player.getStrategy().makeTurn(new FieldWrapper(field), player.getColor()), new Figure(player.getColor()));
        if (path == null) {
            return null;
        }
        for (Move move : rule.getMoves(field, player.getColor())) {
            if (move.path().equals(Arrays.asList(path))) {
                rule.makeMove(field, move);
                steps++;
                return move;
            }
        }
        throw new IllegalArgumentException("Недопустимый ход");
    }

    public boolean gameOver() {
        return getWinner() != null || rule.isDraw(field, getCurrentPlayer().getColor());
    }

    public Player getWinner() {
        for (Player player : players) {
            if (rule.isWin(field, player.getColor())) {
                return player;
            }
        }
        return null;
    }

    public void printField() {
        PrintUtils.printField(field);
    }
}
