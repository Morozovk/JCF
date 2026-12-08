package Package19;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main (String[] args){
        TreeMap<Integer, String> idCoworkers = new TreeMap<>();

        idCoworkers.put(123, "Анна");
        idCoworkers.put(231, "Кирилл");
        idCoworkers.put(543, "Андрей");
        idCoworkers.put(867, "Анна");
        idCoworkers.put(122, "Федор");
        idCoworkers.put(765, "Марина");
        idCoworkers.put(98, "Олег");

        System.out.println("Минимальный ключ " + idCoworkers.firstKey());
        System.out.println("максимальный ключ " + idCoworkers.lastKey());
    }
}



/*
Найдите минимальный и максимальный ключ в TreeMap.
 */