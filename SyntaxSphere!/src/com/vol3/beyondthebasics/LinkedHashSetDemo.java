package com.vol3.beyondthebasics;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		LinkedHashSet<String> names=new LinkedHashSet<>();
		names.add("Renuka");
		names.add("Divya");
		names.add("Dhiva");
		names.add("Div");

System.out.println(names);

       names.remove("Divya");
       System.out.println(names);
	}
}
