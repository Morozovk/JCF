package Package17;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args){
        Map<String, Integer> students = new HashMap<>();

        students.put("Коля", 18);
        students.put("Аня", 17);
        students.put("Андрей", 22);
        students.put("Олег", 23);
        students.put("Таня", 26);
        students.put("Кирилл", 22);
        students.put("Денис", 22);

        printStudentUnder18(students);
    }

    public static void printStudentUnder18(Map<String, Integer> students){
        for(Map.Entry<String, Integer> entry : students.entrySet()){
            if(entry.getValue() < 18) {
            System.out.println(entry.getKey());
                }
        }

    }
}



/*
Реализуйте метод, который печатает из HashMap всех пользователей младше 18 лет.
 */