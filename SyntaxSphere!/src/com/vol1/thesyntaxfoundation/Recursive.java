package com.vol1.thesyntaxfoundation;

public class Recursive {

	
	    // Recursive method to find factorial
	    static int factorial(int n) {

	        if (n == 0) return 1;  // Base condition

	        return n * factorial(n - 1); // Recursive call
	    }

	    // Recursive method to find sum of digits
	    static int sum(int x) {

	        if (x == 0) return 0;  // Base condition

	        return (x % 10) + sum(x / 10); // Recursive call
	    }

	    public static void main(String[] args) {

	        System.out.println("Factorial: " + factorial(5));

	        System.out.println("Sum of digits: " + sum(4567));
	    }
	}
