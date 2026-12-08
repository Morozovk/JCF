package Package16;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<Integer, String> IdAndNames = new HashMap<>();
        IdAndNames.put(1,"Андрей");
        IdAndNames.put(2,"Олег");
        IdAndNames.put(3,"Катя");

        String name = "Кирилл";

        if(IdAndNames.containsValue(name)){
            System.out.println("Участник найден");
        }
        else{
            System.out.println("Участник не обнаружен");
        }
    }
}


/*
Проверьте, есть ли определённое имя в HashMap.
 */