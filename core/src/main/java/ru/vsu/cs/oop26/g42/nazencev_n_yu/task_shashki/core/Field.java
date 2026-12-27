package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Field {
    private final int[][] board;

    public Field (int size){
        if ( size <= 0){
            throw new IllegalArgumentException("Поле такого размера не может сущестовать");
        }
        board = new int[size][size];
    }

    public void setFigure(int r, int c, int figure){
        checkPos(r,c);
        board[r][c] =  figure;
    }

    public int getFigure (int r, int c, int figure){
        checkPos(r,c);
        return board[r][c];
    }

    private void checkPos (int r, int c){
        if(r < 0 || r >= board.length ){
            throw new IndexOutOfBoundsException("Данное поле вне зоны доски");
        }
        if( c < 0 || c >= board[r].length){
            throw new IndexOutOfBoundsException("Данное поле вне зоны доски");
        }
    }

    public int getWeightSize(){
        return board.length;
    }

    public int getHeightSize(){
        return board[0].length;
    }

    public boolean isWin(int figure){


    }
}
