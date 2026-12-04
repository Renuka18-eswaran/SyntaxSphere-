package com.vol1.thesyntaxfoundation.Practice;
//Write	a	program	that	reads	a	temperature	in	Celsius	and	prints	Fahrenheit	using	F	=	C	*	9	/	5	+	32
import java.util.Scanner;
public class Problem1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				System.out.print("Enter the Celsius");
				double c=sc.nextDouble();
				double f=c*9/5+32;
				System.out.print("Celsius to fahrenhiet "+f);
	}

}
