package com.vol1.thesyntaxfoundation;

public class Methods {    // Method with two parameters and an integer return value
    static int add(int a, int b) {

        return a + b;
    }

    // Method with three parameters and an integer return value
    static int multiply(int a, int b, int c) {

        return a * b * c;
    }

    public static void main(String[] args) {

        // Calling add method
        System.out.println(add(5, 7));

        // Calling multiply method
        System.out.println(multiply(6, 7, 8));

    }
}
