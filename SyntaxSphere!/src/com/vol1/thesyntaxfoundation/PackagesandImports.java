package com.vol1.thesyntaxfoundation;

//Import Scanner class from java.util package
import java.util.Scanner;

public class PackagesandImports {
		    public static void main(String[] args) {

	        // Create Scanner object
	        Scanner sc = new Scanner(System.in);

	        // Get user input
	        System.out.print("Enter your name: ");
	        String name = sc.nextLine();

	        // Display the name
	        System.out.println("Welcome, " + name);

	        sc.close();
	    }
	}
