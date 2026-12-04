package com.vol1.thesyntaxfoundation.Practice;
//	Read	a	sentence	and	print	how	many	vowels	it	contains.
import java.util.Scanner;
public class Problem5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a String");
		String s1=sc.nextLine();
		int count=0;
		for(int i=0;i<s1.length();i++) {
			char ch=Character.toLowerCase(s1.charAt(i));

			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			    count++;
		}
		System.out.println(count);

	}
}
