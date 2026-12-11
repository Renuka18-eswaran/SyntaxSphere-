package com.vol3.beyondthebasics;

import java.io.FileReader;
import java.io.IOException;

public class ThrowsException {

    // Declaring exception using throws
    static void readFile() throws IOException {

        FileReader file = new FileReader("student.txt");

        System.out.println("File opened successfully");

        file.close();
    }

    public static void main(String[] args) {

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("File not found or cannot be read");
        }

        System.out.println("Program completed");
    }
}