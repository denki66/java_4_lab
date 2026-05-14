package org.example;

import java.util.List;

/**
 * Главный класс программы.
 * Служит точкой входа для запуска приложения и визуальной проверки
 * корректности парсинга CSV файла.
 */
public class Main {
    /**
     * Главный метод, с которого начинается выполнение программы.
     *
     * @param args Аргументы командной строки
     */
    public static void main(String[] args) {
        CsvParser parser = new CsvParser();

        List<Person> people = parser.loadPersons("foreign_names.csv");

        System.out.println("Всего считано людей: " + people.size());

        for (int i = 0; i < 5; i++) {
            System.out.println(people.get(i).toString());
        }
    }
}