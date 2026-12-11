package com.vol3.beyondthebasics;
//throw-manuaaly throw an exception when particular condition occurs.
public class ExceptionHandling2 {

	public static void main(String[] args) {
		int age=20;
		
		if(age<16) {
			throw new ArithmeticException("Not eligible to vote");
		}
		System.out.println("Eligible to vote");
	}
}
