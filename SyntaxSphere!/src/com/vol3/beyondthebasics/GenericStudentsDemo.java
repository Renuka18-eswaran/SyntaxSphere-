package com.vol3.beyondthebasics;

// Generic class
//Generics allow classes, interfaces and methods to work with different data types.
//They provide type safety and reduce the need for type casting.
class Student<T> {

    T value;

    // Method to assign value
    void setValue(T value) {
        this.value = value;
    }

    // Method to return value
    T getValue() {
        return value;
    }
}

public class GenericStudentsDemo {

    public static void main(String[] args) {

        // String type object
        Student<String> student1 = new Student<>();
        student1.setValue("Renuka");

        // Integer type object
        Student<Integer> student2 = new Student<>();
        student2.setValue(101);

        System.out.println("Student Name: " + student1.getValue());
        System.out.println("Student ID: " + student2.getValue());
    }
}