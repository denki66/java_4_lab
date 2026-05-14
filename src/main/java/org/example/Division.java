package org.example;

public class Division {
    private static int counter = 1;
    private int id;
    private String name;

    public Division(String name)
    {
        this.id = counter++;
        this.name = name;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    @Override
    public String toString()
    {
        return "Отдел " +name +" (ID: "+ id+ " )";
    }
}
