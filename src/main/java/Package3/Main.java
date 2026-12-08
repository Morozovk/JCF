package Package3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> text = new ArrayList<>();
        text.add("Привет");
        text.add("Привет Мир");
        text.add("Привет Мир, это Я !");

        System.out.println(Collections.max(text));
    }
}



/*
Создайте ArrayList из строк. Найдите в нём самую длинную строку и выведите её.
 */