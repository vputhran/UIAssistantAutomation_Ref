package com.task.automation.util;

public class DefineCon {
    String str;
    String name;
    int age;

    public static void theConst() {

    }

    DefineCon(String t, int r) {
        System.out.println("default constructor");
        name = t;
        age = r;
    }

    void display() {
        System.out.println("Name is : " + name + "Age is : " + age);
    }

    public static void main(String[] args) {
        DefineCon myCar = new DefineCon("Alex", 32); // Constructor is automatically called
        myCar.display();
    }

}
