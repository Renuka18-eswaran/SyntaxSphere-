package com.vol1.thesyntaxfoundation;

	class Studentt{

	    String name;
	    int age;

	    // 1. No-argument constructor
	    Studentt() {
	        name = "Renuka";
	        age = 20;
	    }

	    // 2. Parameterized constructor
	    Studentt(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    // Display student details
	    void display() {
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println();
	    }
	}

	public class Constructors {

	    public static void main(String[] args) {

	        // Calling no-argument constructor
	        Studentt s1 = new Studentt();
	        s1.display();

	        // Calling parameterized constructor
	        Studentt s2 = new Studentt("Arun", 22);
	        s2.display();
	    }
	}

