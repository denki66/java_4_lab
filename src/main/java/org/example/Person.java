package org.example;

public class Person {
    private int id;
    private String name;
    private String sex;
    private Division division;
    private int salary;
    private String birthday;

    public Person(int id, String name, String sex, Division division, int salary, String birthday)
    {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.division = division;
        this.salary = salary;
        this.birthday = birthday;
    }

    public int getId(){
        return id;
    }
    public String getName()
    {
        return name;
    }
    public String getSex()
    {
        return sex;
    }
    public Division getDivision()
    {
        return division;
    }
    public int getSalary()
    {
        return salary;
    }
    public String getBirthday()
    {
        return birthday;
    }

    @Override
    public String toString()
    {
        return "ID: " + id + ", Имя: " + name + ", Пол: " + sex +
                ", Отдел: " + division.getName() +
                ", ЗП: " + salary + ", ДР: " + birthday;
    }
}
