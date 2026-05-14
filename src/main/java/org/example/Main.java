package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CsvParser parser = new CsvParser();

        List<Person> people = parser.loadPersons("foreign_names.csv");

        System.out.println("Всего считано людей: " + people.size());

        for (int i = 0; i < 5; i++) {
            System.out.println(people.get(i).toString());
        }
    }
}