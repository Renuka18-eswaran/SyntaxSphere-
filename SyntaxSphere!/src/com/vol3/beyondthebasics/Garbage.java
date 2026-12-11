package com.vol3.beyondthebasics;

class Stu {

    int id;
    String name;

    Stu(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        // Local variable: stored in the method's stack frame.
        int age = 20;

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Called by JVM when it decides to collect an object.
    // This method is deprecated; shown only for learning.
    @Override
    protected void finalize() throws Throwable {
        System.out.println(name + " object is being collected");
    }
}

public class Garbage {

    public static void main(String[] args) {

        // STACK: s1 is a local reference variable.
        // HEAP: new Student() creates an object.
        Stu s1 = new Stu(101, "Renuka");

        // Display object data.
        s1.display();

        // STACK: s2 is another local reference.
        // Both s1 and s2 refer to the SAME heap object.
        Stu s2 = s1;

        // Removing one reference does not make the object
        // eligible for GC because s2 still refers to it.
        s1 = null;

        System.out.println("Student: " + s2.name);

        // Removing the last reference makes the object
        // eligible for Garbage Collection.
        s2 = null;

        // Requests the JVM to perform Garbage Collection.
        // It is NOT guaranteed to happen immediately.
        System.gc();

        System.out.println("Program completed");
    }
}

