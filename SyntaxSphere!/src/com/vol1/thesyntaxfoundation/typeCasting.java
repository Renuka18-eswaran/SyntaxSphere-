package com.vol1.thesyntaxfoundation;

public class typeCasting {
	public static void main(String[] args) {

        int num = 45;

        // Widening Type Casting (Small data type to Big data type)
        double result = num;

        long b = 3456778898999909L;

        // Narrowing Type Casting (Big data type to Small data type)
        int narrow = (int) b;

        // Display values
        System.out.println(num);
        System.out.println(result);
        System.out.println(b);
        System.out.println(narrow);

        System.out.print("Java Program");

    }
}
