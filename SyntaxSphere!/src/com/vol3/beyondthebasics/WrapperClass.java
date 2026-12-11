package com.vol3.beyondthebasics;

import java.util.ArrayList;
//Wrapper Class:
//Definition: Wrapper classes are predefined classes in Java
//that convert primitive data types into objects.
public class WrapperClass {


	    public static void main(String[] args) {

	        // 1. Primitive Data Type
	        // Definition: Primitive data types store simple values directly.
	        int mark1 = 85;
	        int mark2 = 90;


	        // 2. Wrapper Class
	        // Definition: Wrapper classes convert primitive data types into objects.
	        Integer m1 = 100;
	        Integer m2 = 200;


	        // 3. Autoboxing
	        // Definition: Automatic conversion of primitive type into wrapper object.
	        Integer m3 = mark1;
	        Integer m4 = mark2;


	        // 4. ArrayList with Wrapper Class
	        // Definition: Collections store objects, so we use Integer instead of int.
	        ArrayList<Integer> marks = new ArrayList<>();

	        marks.add(m3);
	        marks.add(m4);
	        marks.add(95);


	        System.out.println("Student Marks: " + marks);


	        // 5. Unboxing
	        // Definition: Automatic conversion of wrapper object into primitive type.
	        int a = marks.get(0);
	        int b = marks.get(1);


	        // 6. Calculation
	        int total = a + b + marks.get(2);

	        System.out.println("Total Marks: " + total);


	        // 7. parseInt()
	        // Definition: Converts a String containing an integer into primitive int.
	        String bonus = "10";

	        int extra = Integer.parseInt(bonus);

	        System.out.println("Bonus Marks: " + extra);


	        // 8. valueOf()
	        // Definition: Converts a String into an Integer wrapper object.
	        Integer additional = Integer.valueOf("20");

	        System.out.println("Additional Marks: " + additional);


	        // 9. toString()
	        // Definition: Converts an integer into a String.
	        String result = Integer.toString(total);

	        System.out.println("Final Result: " + result);

	    }
	}