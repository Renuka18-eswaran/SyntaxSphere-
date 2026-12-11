package com.vol3.beyondthebasics;
import java.util.HashSet;
public class HashSetDemo {
	// HashSet stores unique elements and does not allow duplicates.
	// It does not maintain insertion order.
	// It does not support index-based access.
	// It allows one null element.
	public static void main(String[] args) {
	    HashSet<String> names= new HashSet<>();
	    
	    names.add("Renuka");
	    names.add("divya");
	    names.add("dhivakar");
	    
	System.out.println(names);
	
	names.remove("dhivakar");
	names.add("dhiva");
	names.add("Dhiva");
	
	System.out.println(names);
	System.out.println(names.size());

	}

}
