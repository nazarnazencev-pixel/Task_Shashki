package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class InClassicWinRule implements Winrule{

    private final int amount;

    public InClassicWinRule(int amount){
        this.amount = amount;
    }

    @Override
    public boolean isWin(Field f, int figure) {
        return false;
    }

    private boolean isWinNow(){
        return false;
    }
}
