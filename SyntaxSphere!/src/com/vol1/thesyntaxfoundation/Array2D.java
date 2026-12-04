package com.vol1.thesyntaxfoundation;
import java.util.Scanner;
public class Array2D {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Get number of rows and columns
	        int row = sc.nextInt();
	        int col = sc.nextInt();

	        // Declare and create a 2D array
	        int arr[][] = new int[row][col];

	        // Get array elements using nested for loop
	        for (int i = 0; i < row; i++) {

	            for (int j = 0; j < col; j++) {

	                arr[i][j] = sc.nextInt();
	            }
	        }

	        // Display 2D array elements
	        for (int i = 0; i < row; i++) {

	            for (int j = 0; j < col; j++) {

	                System.out.print(arr[i][j] + " ");
	            }

	            // Move to the next row
	            System.out.println();
	        }

	        sc.close();
	    }
	}
