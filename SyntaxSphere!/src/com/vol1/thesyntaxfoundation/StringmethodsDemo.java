package com.vol1.thesyntaxfoundation;

import java.util.Scanner;

public class StringmethodsDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get string input
        String s1 = sc.nextLine();

        // Remove leading and trailing spaces
        String t = s1.trim();

        // Print original string
        System.out.println(s1);

        // Print trimmed string
        System.out.println("[" + t + "]");

        // Convert to uppercase
        System.out.println(s1.toUpperCase());

        // Convert to lowercase
        System.out.println(s1.toLowerCase());

        // Get character at index 5
        if (s1.length() > 5) {
            System.out.println(s1.charAt(5));
        }

        // Find first occurrence of a string
        System.out.println(s1.indexOf(t));

        // Find last occurrence of a string
        System.out.println(s1.lastIndexOf(t));

        // Extract substring from index 5 to 15
        if (s1.length() >= 16) {
            System.out.println(s1.substring(5, 16));
        }

        // Split string using comma
        String csv = "apple,banana,orange";

        String[] fruits = csv.split(",");

        // Display array length and third fruit
        System.out.println(fruits.length + " " + fruits[2]);

        sc.close();
    }
}
