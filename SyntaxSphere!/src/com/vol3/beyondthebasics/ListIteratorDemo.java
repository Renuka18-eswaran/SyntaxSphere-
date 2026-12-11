package com.vol3.beyondthebasics;

import java.util.*;

//ListIterator is an interface used to traverse List elements
//in both forward and backward directions.
//It allows adding, updating and removing elements during iteration.
public class ListIteratorDemo {

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();

        names.add("Renuka");
        names.add("Divya");
        names.add("Sowmi");
        names.add("Kavya");

        ListIterator<String> itr = names.listIterator();

        // Forward direction
        System.out.println("Forward Direction:");

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Backward direction
        System.out.println("Backward Direction:");

        while (itr.hasPrevious()) {
            System.out.println(itr.previous());
        }
    }
}


