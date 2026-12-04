package com.vol1.thesyntaxfoundation;

class Sttudent{

    // Static variable – shared by all objects
    static String college = "AVS Engineering College";

    // Final variable – cannot be changed after initialization
    final int id = 101;

    String name;

    Sttudent(String name) {
        this.name = name;
    }

    // Static method
    static void collegeName() {
        System.out.println("College: " + college);
    }

    // Final method – cannot be overridden
    final void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

public class StaticFinal {

    public static void main(String[] args) {

        // Creating two objects
        Sttudent s1 = new Sttudent("Renuka");
        Sttudent s2 = new Sttudent("Arun");

        // Accessing static variable using class name
        try {
			System.out.println(Sttudent.college);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // Calling static method using class name
        Sttudent.collegeName();

        // Calling final method
        s1.display();
        s2.display();

        // Student.college = "ABC College"; // Allowed: static is not final
        // s1.id = 102; // Error: final variable cannot be reassigned
    }
}