package com.vol1.thesyntaxfoundation;

class Student {

    public String name = "Renuka";

    private int age = 20;

    protected String department = "ECE";

    String college = "AVS Engineering College"; // Default access

    public void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("College: " + college);
    }
}

public class AccessModifiers {

    public static void main(String[] args) {

        Student s = new Student();

        // Accessing public variable
        System.out.println(s.name);

        // Accessing protected variable (same package)
        System.out.println(s.department);

        // Accessing default variable (same package)
        System.out.println(s.college);

        // Calling public method
        s.display();

        // s.age; // Error: private variable cannot be accessed here
    }
}
