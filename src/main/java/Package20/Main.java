package Package20;

import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args){
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(1);
        queue.add(2);
        queue.add(1);
        queue.add(4);
        queue.add(10);


        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }

    }
}




/*
Создайте PriorityQueue и добавьте 5 чисел. Выведите их в порядке удаления.
 */