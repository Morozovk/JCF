package Package2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5));
        numbers.add(6);

        for(int number: numbers){
            if(number % 2 == 0){
                System.out.println(number);
            }
        }

    }
}



/*
Напишите программу, которая выводит все чётные числа из ArrayList.
 */