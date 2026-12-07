package com.vol2.objectorientedsaga;

// Parent class
class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

// Child class 1
class Developer extends Employee {

    @Override
    void work() {
        System.out.println("Developer writes code");
    }

    void developProject() {
        System.out.println("Developer develops projects");
    }
}

// Child class 2
class Tester extends Employee {

    @Override
    void work() {
        System.out.println("Tester tests software");
    }
}

// Main class
public class DynamicDispatchDemo {

    public static void main(String[] args) {

        // Parent class reference
        Employee e;

        // Assign Developer object
        e = new Developer();
        e.work();

        // Assign Tester object
        e = new Tester();
        e.work();

        // Assign Employee object
        e = new Employee();
        e.work();
    }
}

