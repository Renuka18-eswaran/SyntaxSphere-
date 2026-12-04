package com.vol1.thesyntaxfoundation;
import java.util.Scanner;
public class JaggedArray {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Get number of rows
	        int row = sc.nextInt();

	        // Create a jagged array (columns not fixed yet)
	        int arr[][] = new int[row][];

	        // Get different column sizes for each row
	        for (int i = 0; i < row; i++) {

	            int col = sc.nextInt();

	            arr[i] = new int[col];
	        }

	        // Get array elements
	        for (int i = 0; i < row; i++) {

	            for (int j = 0; j < arr[i].length; j++) {

	                arr[i][j] = sc.nextInt();
	            }
	        }

	        // Display array elements
	        for (int i = 0; i < row; i++) {

	            for (int j = 0; j < arr[i].length; j++) {

	                System.out.print(arr[i][j] + " ");
	            }

	            System.out.println();
	        }

	        sc.close();
	    }
	}
