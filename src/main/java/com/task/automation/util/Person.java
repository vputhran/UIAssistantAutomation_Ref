package com.task.automation.util;

public class Person {
    String name;
    int age;

    // Default Constructor
    Person() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized Constructor
    Person(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Person p1 = new Person(); // Calls default constructor
        Person p2 = new Person("Alice", 25); // Calls parameterized constructor

        p1.display();
        p2.display();
    }

}
