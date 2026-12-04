package com.vol1.thesyntaxfoundation;
import java.util.Scanner;
public class Userinput {

	public static void main(String[] args) {
				        Scanner sc = new Scanner(System.in);

		        // Get integer input
		        System.out.println("Enter a number:");
		        int num = sc.nextInt();

		        sc.nextLine(); // Consume the leftover newline

		        // Get complete line of text
		        System.out.println("Enter your full name:");
		        String s = sc.nextLine();

		        // Get a single word
		        System.out.println("Enter a word:");
		        String b = sc.next();

		        // Display input values
		        System.out.println("Number: " + num);
		        System.out.println("Full Name: " + s);
		        System.out.println("Word: " + b);

		        sc.close();
		    }
		

	}


