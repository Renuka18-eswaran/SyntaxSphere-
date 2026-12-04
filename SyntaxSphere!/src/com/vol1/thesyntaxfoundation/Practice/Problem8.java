package com.vol1.thesyntaxfoundation.Practice;
// create a Book	class	with	a	constructor,	a	static	counter	of	books	created,	and	a final ISBN	

	class Book {

	    String title;

	    // Static counter shared by all Book objects
	    static int count = 0;

	    // Final ISBN cannot be changed after initialization
	    final long ISBN;

	    // Constructor
	    Book(String title, long ISBN) {

	        this.title = title;
	        this.ISBN = ISBN;

	        count++; // Increase count whenever an object is created
	    }

	    // Display book details
	    void display() {

	        System.out.println("Book Title: " + title);
	        System.out.println("ISBN: " + ISBN);
	    }
	}

	public class Problem8 {

	    public static void main(String[] args) {

	        // Creating book objects
	        Book b1 = new Book("Java Programming", 1234567890L);
	        Book b2 = new Book("Python Programming", 9876543210L);
	        Book b3 = new Book("C Programming", 1122334455L);

	        // Display book details
	        b1.display();
	        b2.display();
	        b3.display();

	        // Display total books created
	        System.out.println("Total Books Created: " + Book.count);
	    }
}