package com.vol3.beyondthebasics;
//LinkedList is a doubly linked list that stores elements in nodes.
//It maintains insertion order and allows duplicate elements.
//It supports index-based access.
//It allows insertion and deletion at both ends.
//It can also be used as a Queue or Deque.
import java.util.LinkedList;

public class Linkedlist {

	public static void main(String[] args) {
		LinkedList<String> names=new LinkedList<>();
		names.add("Renuka");
		names.add("Divya");
		names.add("Dhiva");
		names.add("sowmi");
		names.add("Karthi");

		System.out.println(names);
		
		names.addFirst("Nimmi");
		names.set(3, "Dive");
		names.removeLast();
		System.out.println(names);
		System.out.print(names.size());
}
}