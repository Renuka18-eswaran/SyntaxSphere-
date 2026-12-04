package com.vol1.thesyntaxfoundation.Practice;
//Write	a	recursive	method	that	returns	the	sum	of	numbers	from	1	to	n.
import java.util.Scanner;
public class Problem7 {
	    // Recursive method to calculate sum from 1 to n
	    static int sum(int n) {

	        if (n == 0) return 0; // Base condition

	        return n + sum(n - 1); // Recursive call
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();

	        // Calling recursive method
	        System.out.println("Sum: " + sum(n));

	        sc.close();
	    }
	}