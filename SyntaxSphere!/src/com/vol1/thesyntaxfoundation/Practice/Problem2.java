package com.vol1.thesyntaxfoundation.Practice;
//Write	a	program	that	reads	three	numbers	and	prints	the	largest	using	nested	if.
import java.util.Scanner;
public class Problem2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a  number 1:");
		int a=sc.nextInt();
		System.out.println("enter a  number 2:");
		int b=sc.nextInt();
		System.out.println("enter a  number 3:");
		int c=sc.nextInt();
  if(a>b && a>c) {
	  System.out.print("a is greatest");
  }
  if(b>c && b>a) {
	  System.out.print("b is greatest");
  }
  else {
	  System.out.print("c is greatest");
  }
	}

}
