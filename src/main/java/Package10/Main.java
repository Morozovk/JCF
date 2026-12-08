package Package10;

import java.util.LinkedList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> task = new LinkedList<>();

        task.add("Задача 1");
        task.add("Задача 2");
        task.add("Задача 3");

        ListIterator<String> iterator = task.listIterator();
        System.out.println("Вперед");
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

        System.out.println("Назад");
        while (iterator.hasPrevious()){
            System.out.println(iterator.previous());
        }
    }
}



/*
Используйте ListIterator для прохода по LinkedList в обоих направлениях.
 */