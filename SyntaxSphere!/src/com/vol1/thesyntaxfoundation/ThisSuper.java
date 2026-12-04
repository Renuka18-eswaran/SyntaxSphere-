package com.vol1.thesyntaxfoundation;

	// Parent class
	class Animal {

	    String name = "Animal";

	    void display() {
	        System.out.println("Parent class method");
	    }
	}

	// Child class
	class Dog extends Animal {

	    String name = "Dog";

	    void show() {

	        // Using this keyword
	        System.out.println("Current class: " + this.name);

	        // Using super keyword
	        System.out.println("Parent class: " + super.name);

	        // Calling parent class method
	        super.display();
	    }
	}

	public class ThisSuper {

	    public static void main(String[] args) {

	        Dog d = new Dog();

	        d.show();
	    }
	}

