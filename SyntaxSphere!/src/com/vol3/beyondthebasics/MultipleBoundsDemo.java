package com.vol3.beyondthebasics;

interface Printable {
    void print();
}

interface Showable {
    void show();
}

class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Details<T extends Employee & Printable & Showable> {

    T obj;

    Details(T obj) {
        this.obj = obj;
    }

    void display() {
        obj.work();
        obj.print();
        obj.show();
    }
}

class Developer extends Employee implements Printable, Showable {

    public void print() {
        System.out.println("Printing employee details");
    }

    public void show() {
        System.out.println("Showing employee information");
    }
}

public class MultipleBoundsDemo {

    public static void main(String[] args) {

        Developer d = new Developer();

        Details<Developer> data = new Details<>(d);

        data.display();
    }
}