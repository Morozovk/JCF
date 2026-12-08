package Package13;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
      Set<String> names = new HashSet<>(List.of("Анна","Кирилл","Денис"));
      names.add("Олег");

      String name = "Кирилл";

      if(names.contains(name)){
          System.out.println("Имя " + name + " присутствует");
      }
      else{
          System.out.println("Имя отсутствует");
      }

    }
}


/*
Создайте HashSet, содержащий набор имен. Напишите программу, которая проверяет,
содержится ли ваше имя в множестве, и выводит соответствующее сообщение.
 */