package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.app;

import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Example;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Enter a:");
        int a = scanner.nextInt();
        System.out.printf("Result is: %d", Example.solve(a));
    }
}
