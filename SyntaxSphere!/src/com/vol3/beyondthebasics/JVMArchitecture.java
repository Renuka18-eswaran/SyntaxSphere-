package com.vol3.beyondthebasics;

/*
 * JVM ARCHITECTURE - ALL IN ONE
 *
 * JVM COMPONENTS:
 *
 * 1. CLASS LOADER
 *    Loads .class files into JVM memory.
 *
 * 2. METHOD AREA
 *    Stores class-related information and static data.
 *
 * 3. HEAP
 *    Stores objects and arrays.
 *
 * 4. JAVA STACK
 *    Stores method frames and local variables.
 *
 * 5. PC REGISTER
 *    Tracks the current instruction for each thread.
 *
 * 6. EXECUTION ENGINE
 *    Executes Java bytecode.
 *
 * 7. INTERPRETER
 *    Executes bytecode instructions.
 *
 * 8. JIT COMPILER
 *    Compiles frequently executed code into
 *    native machine code for better performance.
 *
 * 9. GARBAGE COLLECTOR
 *    Reclaims memory occupied by unreachable objects.
 *
 * 10. JNI
 *     Allows Java code to interact with native code.
 */

// Student class
class Stuent {

    // Static variable: class-related data
    static String college = "AVS College";

    // Instance variables: stored in the object
    int id;
    String name;

    // Constructor
    Stuent(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Instance method
    void display() {

        // Local variable: stored in the method's stack frame
        int age = 20;

        System.out.println("Student Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
    }
}

public class JVMArchitecture {

    public static void main(String[] args) {

        // CLASS LOADER:
        // JVM loads Main and Student classes when required.

        System.out.println("JVM Architecture Demo");

        // HEAP:
        // Creates a Student object in heap memory.
        Stuent s = new Stuent(101, "Renuka");

        // JAVA STACK:
        // Main method and display method use stack frames.
        s.display();

        // EXECUTION ENGINE:
        // Executes the bytecode for these operations.
        int a = 10;
        int b = 20;
        int result = a + b;

        System.out.println("Addition: " + result);

        // HEAP:
        // Creating another object.
        Stuent s2 = new Stuent(102, "Divya");

        s2.display();

        // GARBAGE COLLECTION:
        // Removing the reference to the first object.
        s = null;

        // Requests garbage collection.
        // JVM is not guaranteed to run it immediately.
        System.gc();

        System.out.println("Program Completed");
    }
}

