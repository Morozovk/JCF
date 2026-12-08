package Package7;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> tasks = new LinkedList<>();

        tasks.add("Добавить изображение");
        tasks.add("Добавить видео");
        tasks.add("Добавить звук");

        while(!tasks.isEmpty()){
            String task = tasks.poll();
            System.out.println("Выполняю задачу: " + task);
        }
    }
}



/*
Реализуйте очередь задач с LinkedList. Добавьте 3 задачи и обработайте их в порядке поступления.
 */