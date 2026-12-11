package com.vol3.beyondthebasics;

import java.util.TreeMap;

public class TreeMapDemo {
	// TreeMap stores data in key-value pairs.
	// It does not allow duplicate keys but allows duplicate values.
	// It automatically sorts keys in ascending order by default.
	// It does not allow null keys with natural ordering.

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Priya");
        students.put(101, "Renuka");
        students.put(105, "Kavya");
        students.put(102, "Divya");
        students.put(104, "Sowmi");

        System.out.println("First Key: " + students.firstKey());
        System.out.println("Last Key: " + students.lastKey());
        System.out.println("Higher Key of 102: " + students.higherKey(102));
        System.out.println("Lower Key of 102: " + students.lowerKey(102));
    }
}