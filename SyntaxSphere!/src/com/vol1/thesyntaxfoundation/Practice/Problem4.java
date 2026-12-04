package com.vol1.thesyntaxfoundation.Practice;
//Create	an	int[]	of	6	numbers	and	print	the	sum	and	average.
import java.util.Scanner;
public class Problem4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[6];
		int sum=0;
		System.out.println("enter the 6 elements");
		for(int i=0;i<6;i++) {
			arr[i]=sc.nextInt();
			sum=sum+arr[i];
		}
		System.out.println(sum);
       double average=(double) sum/6;
		System.out.println(average);
	}

}
