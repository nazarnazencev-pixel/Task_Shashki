package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core;

public interface NEField {

    int getWidth();

    int getHeight();

    Figure getFigure(int r, int c);

    boolean isInside(int r, int c);

}
