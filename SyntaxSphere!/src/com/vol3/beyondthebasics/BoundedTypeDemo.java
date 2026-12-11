package com.vol3.beyondthebasics;

class Calculator<T extends Number> {

    T value;

    Calculator(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value: " + value);
        System.out.println("Double Value: " + value.doubleValue());
    }
}

public class BoundedTypeDemo {

    public static void main(String[] args) {

        Calculator<Integer> c1 = new Calculator<>(100);
        Calculator<Double> c2 = new Calculator<>(25.5);

        c1.display();
        c2.display();

        // Calculator<String> c3 = new Calculator<>("Renuka");
        // This gives a compilation error.
    }
}