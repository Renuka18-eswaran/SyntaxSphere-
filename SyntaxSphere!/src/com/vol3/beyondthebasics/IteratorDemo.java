package com.vol3.beyondthebasics;
//Iterator is an interface used to traverse collection elements one by one.
//It allows us to access and remove elements during iteration.
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Renuka");
        names.add("Divya");
        names.add("Sowmi");
        names.add("Kavya");

        // Creating Iterator
        Iterator<String> itr = names.iterator();

        // Traversing elements
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}