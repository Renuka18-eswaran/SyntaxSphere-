package com.vol2.objectorientedsaga;

// Parent class
class Person {

    Person() {
        System.out.println("Person constructor");
    }
}

// Child class
class Employeee extends Person {

    Employeee() {
        this(101);
        System.out.println("Default Employee constructor");
    }

    Employeee(int id) {
        super();
        System.out.println("Employee ID: " + id);
    }
}

// Main class
public class ConstructorChaining {

    public static void main(String[] args) {

        Employeee e = new Employeee();
    }
}