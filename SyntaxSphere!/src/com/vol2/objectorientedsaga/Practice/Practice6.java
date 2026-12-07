package com.vol2.objectorientedsaga.Practice;

import java.util.ArrayList;

// Book class
class Book {

    String title;

    Book(String title) {
        this.title = title;
    }

    void display() {
        System.out.println("Book: " + title);
    }
}

// Library class
class Library {

    private ArrayList<Book> books;

    // Constructor
    Library() {

        books = new ArrayList<>();

        // Creating Book objects inside Library constructor
        books.add(new Book("Java Programming"));
        books.add(new Book("Python Basics"));
        books.add(new Book("Data Structures"));
    }

    void displayBooks() {

        System.out.println("Library Books:");

        for (Book b : books) {
            b.display();
        }
    }
}

// Main class
public class Practice6{

    public static void main(String[] args) {

        Library library = new Library();

        library.displayBooks();
    }
}
