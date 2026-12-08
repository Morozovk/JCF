package Package12;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);

        int findNumber = 9;

        boolean found = numbers.contains(findNumber);

        System.out.println(found);
    }
}


/*
Добавьте в HashSet 10 чисел. Проверьте, содержит ли он заданное число.
 */