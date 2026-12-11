package com.vol3.beyondthebasics;
//TreeSet stores unique elements and does not allow duplicates.
//It automatically sorts elements in ascending order by default.
//It does not support index-based access.
//It does not allow null elements with natural ordering.
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<Integer> numbers=new TreeSet<>();
		numbers.add(20);
		numbers.add(10);
		numbers.add(90);
		numbers.add(30);
	
		System.out.print(numbers);
	}

}
