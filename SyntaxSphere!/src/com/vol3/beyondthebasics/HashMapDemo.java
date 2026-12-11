package com.vol3.beyondthebasics;
//HashMap stores data in key-value pairs.
//It does not allow duplicate keys but allows duplicate values.
//It does not guarantee insertion order.
//It allows one null key and multiple null values.
import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<Integer,String>Employes=new HashMap<>();
		Employes.put(101,"Renuka");
		Employes.put(102,"Divya");
		Employes.put(103,"Dhivaa");
		Employes.put(104,"Sowmi");
		Employes.put(105,"Karthi");

		System.out.println(Employes);
		System.out.println(Employes.get(103));
		System.out.println(Employes.put(102,"div"));
		System.out.println(Employes.remove(105));
		System.out.println(Employes.size());
	}

}
