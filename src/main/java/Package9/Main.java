package Package9;

import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LinkedList <Integer> numbers = new LinkedList<>(List.of(1,2,3,4,5));
        int sum = 0;

        for(int number : numbers){
               sum = sum + number;
            }
            System.out.println(sum);
    }
}



/*
Создайте LinkedList из целых чисел. Напишите программу, которая вычисляет сумму элементов списка.
 */