package com.vol1.thesyntaxfoundation;

public class StringbuilderandBuffer {

	
	    public static void main(String[] args) {

	        // StringBuilder example
	        StringBuilder sb = new StringBuilder("Java");

	        // Add text
	        sb.append(" is fun");

	        // Insert text
	        sb.insert(4, " Programming");

	        // Display StringBuilder
	        System.out.println("StringBuilder: " + sb);


	        // StringBuffer example
	        StringBuffer sf = new StringBuffer("Hello");

	        // Add text
	        sf.append(" Java");

	        // Insert text
	        sf.insert(5, " World");

	        // Display StringBuffer
	        System.out.println("StringBuffer: " + sf);

	    }
	}

