package com.vol3.beyondthebasics;
//forEach() is a method used to iterate through each element
//in a collection and perform an operation on it.
import java.util.ArrayList;

public class ForEachMethodDemo {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Renuka");
        names.add("Divya");
        names.add("Sowmi");
        names.add("Kavya");

        names.forEach(name -> {
            System.out.println(name);
        });
    }
}