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

        private final NEField field;

        private final Figure figure;

        public FieldWrapper(NEField field, Figure figure) {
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
            Position p = convert(new Position(r, c));
            Figure real = field.getFigure(p.row(), p.col());
            if (real == null) {
                return null;
            }
            // отдаем копию, чтобы настоящую шашку нельзя было изменить
            Figure copy = new Figure(real.getColor());
            if (real.isKing()) {
                copy.makeKing();
            }
            return copy;
        }

        @Override
        public int getForward(int color) {
            int forward = field.getForward(color);
            return isFlipped() ? -forward : forward;
        }

        private boolean isFlipped() {
            return figure.getColor() == Figure.BLACK;
        }

        // переводит координаты и туда, и обратно: поворот на 180 градусов
        private Position convert(Position p){
            if (!isFlipped()) {
                return  new Position(p.row(), p.col());
            }
            else {
                return new Position(field.getHeight() - p.row() - 1,
                        field.getWidth() - p.col() - 1);
            }
        }

        private List<Position> convert(List<Position> path) {
            List<Position> result = new ArrayList<>();
            for (Position p : path) {
                result.add(convert(p));
            }
            return result;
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
        FieldWrapper wrapper = new FieldWrapper(field, new Figure(player.getColor()));
        Position[] path = player.getStrategy().makeTurn(wrapper, new Figure(player.getColor()));
        if (path == null) {
            return null;
        }
        List<Position> realPath = wrapper.convert(Arrays.asList(path));
        for (Move move : rule.getMoves(field, player.getColor())) {
            if (move.path().equals(realPath)) {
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
        // кому нечем ходить, тот проиграл
        if (rule.getMoves(field, getCurrentPlayer().getColor()).isEmpty()) {
            return players.get((steps + 1) % 2);
        }
        return null;
    }

    public void printField() {
        Player viewer = getViewer();
        FieldWrapper wrapper = new FieldWrapper(field, new Figure(viewer.getColor()));
        PrintUtils.printField(wrapper, isSwapColors());
    }

    // ход в координатах того, кто сейчас смотрит на доску
    public Move viewMove(Move move) {
        FieldWrapper wrapper = new FieldWrapper(field, new Figure(getViewer().getColor()));
        return new Move(wrapper.convert(move.path()), wrapper.convert(move.captured()));
    }

    // каким цветом показывать шашки игрока на экране
    public int getShownColor(Player player) {
        if (!isSwapColors()) {
            return player.getColor();
        }
        return player.getColor() == Figure.WHITE ? Figure.BLACK : Figure.WHITE;
    }

    // доска поворачивается к человеку: в ход случайной стратегии она не крутится
    private Player getViewer() {
        Player current = getCurrentPlayer();
        if (current.getStrategy() instanceof ConsoleStrategy) {
            return current;
        }
        Player other = players.get((steps + 1) % 2);
        return other.getStrategy() instanceof ConsoleStrategy ? other : players.get(0);
    }

    private boolean isSwapColors() {
        Player viewer = getViewer();
        return viewer.isAlwaysWhite() && viewer.getColor() == Figure.BLACK;
    }
}
