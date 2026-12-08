package Package21;

import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args){
        ArrayDeque<Integer> numbers = new ArrayDeque<>();

        numbers.add(2);
        numbers.add(10);
        numbers.add(1);
        numbers.add(13);
        numbers.add(16);

        while(!numbers.isEmpty()){
            System.out.println(numbers.pollFirst());


        }
    }
}



/*
Создайте ArrayDeque, добавьте 5 элементов и выведите их.
 */