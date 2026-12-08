package Package5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5));

        int maxNumber = Collections.max(numbers);
        System.out.println(maxNumber);
    }
}



/*
Создайте ArrayList из целых чисел. Напишите программу, которая находит и выводит максимальное число из списка.
 */