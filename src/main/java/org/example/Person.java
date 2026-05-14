package org.example;

/**
 * Класс, представляющий сущность "Человек" (сотрудник).
 * Содержит личные данные сотрудника и информацию о его работе
 */
public class Person {
    /**
     *  Уникальный идентификатор человека, берется из файла.
     */
    private int id;
    /**
    * Имя сотрудника (из csv файла)
    */
    private String name;
    /**
     *  Пол сотрудника (Male / Female)
     */
    private String sex;
    /**
     * Ссылка на объект подразделения, в котором работает сотрудник
     */
    private Division division;
    /**
     * Заработная плата сотрудника
     */
    private int salary;
    /**
     * Дата рождения сотрудника в строковом формате
     */
    private String birthday;

    /**
     * Основной конструктор для инициализации всех полей сущности "Человек".
     *
     * @param id       Уникальный идентификатор
     * @param name     Имя человека
     * @param sex      Пол
     * @param division Объект подразделения (сущность Division)
     * @param salary   Заработная плата
     * @param birthday Дата рождения
     */
    public Person(int id, String name, String sex, Division division, int salary, String birthday)
    {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.division = division;
        this.salary = salary;
        this.birthday = birthday;
    }

    /** @return Возвращает ID человека */
    public int getId(){
        return id;
    }
    /** @return Возвращает имя человека */
    public String getName()
    {
        return name;
    }
    /** @return Возвращает пол человека */
    public String getSex()
    {
        return sex;
    }
    /** @return Возвращает объект подразделения человека */
    public Division getDivision()
    {
        return division;
    }
    /** @return Возвращает размер зарплаты */
    public int getSalary()
    {
        return salary;
    }
    /** @return Возвращает дату рождения */
    public String getBirthday()
    {
        return birthday;
    }

    /**
     * Переопределенный метод для вывода полной информации о человеке.
     *
     * @return Строка со всеми данными сотрудника
     */
    @Override
    public String toString()
    {
        return "ID: " + id + ", Имя: " + name + ", Пол: " + sex +
                ", Отдел: " + division.getName() +
                ", ЗП: " + salary + ", ДР: " + birthday;
    }
}
