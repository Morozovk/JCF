package Package8;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList <String> text = new LinkedList<>();

        text.add("Привет, как дела ?");
        text.add("Как дела ?");
        text.add("Дела хорошо");
        text.add("У тебя как ?");
        text.add("У меня супер!");

        System.out.println(text.getFirst());
        System.out.println(text.getLast());
    }
}



/*
Создайте LinkedList, содержащий несколько строк. Напишите программу, которая печатает первый и последний элементы списка.
 */