package Package15;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Set<Integer> numbers = new TreeSet<>(List.of(1,2,3,4,5));

        numbers.add(13);
        numbers.add(0);

        System.out.println(numbers);
    }
}



/*
Создайте TreeSet из 5 чисел и выведите его. Обратите внимание на порядок.
 */