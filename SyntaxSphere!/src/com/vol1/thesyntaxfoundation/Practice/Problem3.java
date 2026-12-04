package com.vol1.thesyntaxfoundation.Practice;
//Print	the	multiplication	table	of	any	number	read	from	the	user.
import java.util.Scanner;
public class Problem3 {
    public static void main(String[]args) {
    	Scanner sc=new Scanner (System.in);
    	System.out.println("enter a TABle");
    	int n=sc.nextInt();
    	for(int i=1;i<=20;i++) {
    		System.out.println(i+"*"+n+"="+i*n);}
    	}
}
