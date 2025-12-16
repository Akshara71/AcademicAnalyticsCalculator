package model;


public class Person {

    protected String name;

    // ✅ ADD THIS CONSTRUCTOR
    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}


