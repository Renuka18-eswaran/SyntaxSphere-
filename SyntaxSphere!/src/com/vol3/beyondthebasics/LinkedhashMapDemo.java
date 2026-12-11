package com.vol3.beyondthebasics;
//LinkedHashMap stores data in key-value pairs.
//It does not allow duplicate keys but allows duplicate values.
//It maintains insertion order.
//It allows one null key and multiple null values.
import java.util.LinkedHashMap;

public class LinkedhashMapDemo {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> Employees = new LinkedHashMap<>();

        // Adding employees
        Employees.put(101, "Renuka");
        Employees.put(102, "Divya");
        Employees.put(103, "Dhivaa");
        Employees.put(104, "Sowmi");
        Employees.put(105, "Karthi");

        // Display employees
        System.out.println("Employees: " + Employees);

        // Get value using key
        System.out.println("Employee 103: " + Employees.get(103));

        // Update existing key
        Employees.put(102, "Priya");

        // Remove an employee
        Employees.remove(105);

        // Display updated map
        System.out.println("Updated Employees: " + Employees);

        // Display size
        System.out.println("Total Employees: " + Employees.size());
    }
}