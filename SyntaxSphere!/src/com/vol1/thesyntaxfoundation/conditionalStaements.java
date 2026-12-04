package com.vol1.thesyntaxfoundation;
import java.util.Scanner;

public class conditionalStaements {	
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // if-else: Check whether a number is even or odd
	        int num = sc.nextInt();

	        if (num % 2 == 0) {
	            System.out.println("Even");
	        } else {
	            System.out.println("Odd");
	        }

	        // if-else-if: Check the number range
	        int num1 = sc.nextInt();

	        if (num1 > 30 && num1 < 40) {
	            System.out.println("Average");
	        } else if (num1 > 50 && num1 < 60) {
	            System.out.println("Good");
	        } else {
	            System.out.println("Better");
	        }

	        // Nested if: An if statement inside another if statement
	        int age = sc.nextInt();

	        if (age >= 18) {
	            if (age >= 21) {
	                System.out.println("Eligible for both age conditions");
	            } else {
	                System.out.println("Eligible for 18+ condition only");
	            }
	        } else {
	            System.out.println("Not eligible");
	        }

	        // switch: Display the day based on the number
	        int day = sc.nextInt();

	        switch (day) {
	            case 1:
	                System.out.println("Monday");
	                break;

	            case 2:
	                System.out.println("Tuesday");
	                break;

	            case 3:
	                System.out.println("Wednesday");
	                break;

	            case 4:
	                System.out.println("Thursday");
	                break;

	            case 5:
	                System.out.println("Friday");
	                break;

	            case 6:
	                System.out.println("Saturday");
	                break;

	            case 7:
	                System.out.println("Sunday");
	                break;

	            default:
	                System.out.println("Invalid day");
	        }

	        sc.close();
	    }
	}

