package com.vol3.beyondthebasics;
// Functional Interface

@FunctionalInterface
interface Stdent {
    void greet(String name);
}

public class LambdaExercise {
    public static void main(String[] args) {

        // Lambda Expression
        Stdent s = name -> System.out.println("Welcome " + name);

        // Calling the method
        s.greet("Renuka");
        s.greet("Divya");
    }
}