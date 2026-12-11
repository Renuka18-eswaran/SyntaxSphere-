package com.vol3.beyondthebasics;

public class GenericMethodDemo {

    public static <T> void display(T value) {
        System.out.println(value);
    }

    public static void main(String[] args) {

        display("Renuka");
        display(100);
        display(25.5);
        display('A');
    }
}