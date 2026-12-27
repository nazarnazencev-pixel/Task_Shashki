package ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.app;

import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Field;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Game;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.InClassicWinRule;
import ru.vsu.cs.oop26.g42.nazencev_n_yu.task_shashki.core.Player;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите размер поля");
        Field f =  null;
        do{
            try {
                int size = scanner.nextInt();
                f = new Field(size);
                break;
            } catch (Exception ex){
                ex.printStackTrace();
                System.out.printf("Ошибка ввода: %s", ex.getMessage());
                System.out.println("Повторите Ввод");
            }
        } while (true);
        System.out.printf("Введите имя первого игрока");
        String name = scanner.nextLine();
        Player p1 = new Player( name, 1);
        System.out.printf("Введите имя первого игрока");
        name = scanner.nextLine();
        Player p2 = new Player( name, 2);

        Game g = new Game(f, new InClassicWinRule(),p1, p2);

        while (!g.isEndGame()){
            g.nextStep();
        }

        Player winner = g.getWinner();
        if(winner == null) {
            System.out.println("Игра закончена, победила дружба");
        }
        else {
            System.out.println("Игра закончена, победил игрок - " + winner.getName());
        }

    }
}
