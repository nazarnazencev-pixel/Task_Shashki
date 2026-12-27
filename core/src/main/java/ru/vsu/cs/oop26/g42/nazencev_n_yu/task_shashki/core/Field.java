package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public class Field {
    private final Piece[][] board;

    public Field (int size){
        if ( size <= 0){
            throw new IllegalArgumentException("Поле такого размера не может сущестовать");
        }
        board = new Piece[size][size];
    }

    public void setFigure(int r, int c, Piece figure){
        checkPos(r,c);
        board[r][c] =  figure;
    }

    public Piece getFigure (int r, int c){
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

    public int getWidth(){
        return board.length;
    }

    public int getHeight(){
        return board[0].length;
    }

}
