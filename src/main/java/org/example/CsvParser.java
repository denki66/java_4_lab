package org.example;

import com.opencsv.CSVReader;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Класс, отвечающий за чтение и парсинг CSV файла.
 * Содержит логику преобразования текстовых строк из файла в Java-объекты.
 */
public class CsvParser {

    /**
     * Метод для загрузки списка людей из указанного CSV файла.
     * Читает файл построчно, разбивает строки по заданному разделителю и формирует
     * объекты сущностей {@link Person} и {@link Division}. Одинаковые подразделения не дублируются.
     *
     * @param filePath Относительный путь к CSV файлу (файл должен лежать в папке resources)
     * @return Список (List) объектов типа Person, считанных из файла
     */
    public  List<Person> loadPersons(String filePath)
    {
        List<Person> persons = new ArrayList<>();

        Map<String, Division> divisions = new HashMap<>();
        char separator = ';';

        try(InputStream in = getClass().getClassLoader().getResourceAsStream(filePath);
        CSVReader reader = in == null ? null : new CSVReader(new InputStreamReader(in),separator))
        {
            if(reader ==null){
                System.out.println("Файл не найден.");
                return persons;
            }
            String[] line;
            boolean isFirstRow = true;

            while((line = reader.readNext())!=null)
            {
                if(isFirstRow)
                {
                    isFirstRow = false;
                    continue;
                }

                int id = Integer.parseInt(line[0]);
                String name = line[1];
                String sex = line[2];
                String birthday = line[3];
                String divName = line[4];
                int salary = Integer.parseInt(line[5]);

                Division div = divisions.get(divName);
                if(div ==null){
                    div = new Division(divName);
                    divisions.put(divName,div);
                }

                Person p = new Person(id,name, sex, div, salary, birthday);
                persons.add(p);
            }

        } catch (Exception e) {
            System.out.println("Что-то пошло не так при чтении файла: " + e.getMessage());
        }
        return persons;
    }
}
