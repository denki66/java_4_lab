package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Класс для модульного тестирования (Unit-тестов) логики парсинга CSV файла.
 * Проверяет работоспособность методов класса {@link CsvParser}.
 */
class CsvParserTest {

    /**
     * Тестирует метод чтения из файла loadPersons.
     * Проверяет, что список создается корректно, количество считанных записей
     * соответствует тестовому файлу, и все поля первого объекта заполнены правильно.
     */
    @Test
    void testLoadPersons() {
        CsvParser parser = new CsvParser();

        List<Person> people = parser.loadPersons("test_names.csv");


        assertNotNull(people, "Список людей не должен быть null");

        assertEquals(5, people.size(), "Должно быть считано ровно 2 человека");

        Person firstPerson = people.get(0);

        assertEquals(28281, firstPerson.getId());
        assertEquals("Aahan", firstPerson.getName());
        assertEquals("Male", firstPerson.getSex());
        assertEquals("I", firstPerson.getDivision().getName());
        assertEquals(4800, firstPerson.getSalary());
        assertEquals("15.05.1970", firstPerson.getBirthday());
    }
}
