package com.vol3.beyondthebasics;
//ArrayList is a dynamic array in Java that stores elements in insertion order.
//It allows duplicate elements and provides index-based access.
//Its size can grow or shrink dynamically.
import java.util.ArrayList;

public class Arraylistdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         ArrayList<String> names =new ArrayList<>();
         names.add("Renuka");
         names.add("Divya");
         
         System.out.print(names);
         names.set(0,"Dhiva");
         System.out.print(names);
         }

}
