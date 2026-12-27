package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

import java.util.*;

public class Game {

    private final Field field;

    private final Winrule wr;

    private final List<Player> players;

    private int steps = 0;

    public Game(Field field, Winrule wr,  Player p1, Player p2){
        this.field = field;
        players = new ArrayList<>();
        players.add(p1);
        players.add(p2);
        this.wr = wr;
    }

    public void nextStep (){

    }

    public boolean isEndGame(){
        return getWinner() != null || steps >= field.getWeightSize() * field.getHeightSize();
    }

    public Player getWinner(){
        for (Player p : players){
            if(wr.isWin(field , p.getFigure())){
                return  p;
            }
        }
        return  null;
    }
}
