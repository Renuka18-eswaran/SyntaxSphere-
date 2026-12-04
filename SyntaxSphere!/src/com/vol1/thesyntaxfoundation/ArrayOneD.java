package com.vol1.thesyntaxfoundation;
import java.util.Scanner;


public class ArrayOneD {
		    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Get array size
	        int n = sc.nextInt();

	        // Declare and create a one-dimensional array
	        int arr[] = new int[n];

	        // Get array elements from user
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Display all array elements
	        System.out.println("Array Elements:");
	        for (int i = 0; i < n; i++) {
	            System.out.println(arr[i]);
	        }

	        // Find array length
	        System.out.println("Array Length: " + arr.length);

	        // Display first element
	        System.out.println("First Element: " + arr[0]);

	        // Display last element
	        System.out.println("Last Element: " + arr[n - 1]);

	        sc.close();
	    }
	}

