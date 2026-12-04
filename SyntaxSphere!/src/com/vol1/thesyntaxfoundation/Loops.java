package com.vol1.thesyntaxfoundation;
import java.util.Scanner;
public class Loops {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        // FOR LOOP: Prints numbers from 0 to n
		        int n = sc.nextInt();

		        for (int i = 0; i <= n; i++) {
		            System.out.println(i);
		        }

		        // WHILE LOOP: Repeats while the condition is true
		        int a = sc.nextInt();

		        while (a < 0) {
		            System.out.println(a);
		            a++;
		        }

		        // DO-WHILE LOOP: Executes at least once
		        int k = sc.nextInt();

		        do {
		            System.out.println(k);
		            k++;
		        } while (k < 5);

		        sc.close();
		    }
		}



