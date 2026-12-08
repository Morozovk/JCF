package Package4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5));
        int sum = 0;

        for(int number : numbers){
            sum = sum + number;
        }

        System.out.println(sum);

    }
}



/*
Создайте ArrayList из целых чисел. Напишите программу, которая вычисляет и выводит сумму всех чисел в списке.
 */