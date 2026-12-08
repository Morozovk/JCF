package Package14;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> text = new LinkedHashSet<>(List.of("Тест","Тест был успешен","Тестирвоание проведено успешно",
                "Задача отклонена","Задача в разработке","Обнаружен дефект","Новая задача"));

        text.add("Проверка добавления элемента");

        System.out.println(text);
    }
}



/*
Создайте LinkedHashSet и добавьте в него 5 строк. Проверьте порядок элементов при выводе.
 */