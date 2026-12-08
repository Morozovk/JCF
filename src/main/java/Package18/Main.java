package Package18;

import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main (String[] args){
        Map<Integer,String> coworkers = new LinkedHashMap<>();

        coworkers.put(1, "Анастасия");
        coworkers.put(2, "Коля");
        coworkers.put(3, "Катя");
        coworkers.put(4, "Лена");
        coworkers.put(5, "Петр");

        System.out.println(coworkers);
    }
}



/*
Создайте LinkedHashMap и добавьте в него 5 элементов. Выведите их в порядке добавления.
 */