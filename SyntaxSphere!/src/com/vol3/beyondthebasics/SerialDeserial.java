package com.vol3.beyondthebasics;


import java.io.*;

// Serializable allows Student objects to be converted into bytes.
class Studen implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    String department;

    // Constructor to initialize student details.
    Studen(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}

public class SerialDeserial {

    public static void main(String[] args) {

        try {

            // Creating a Student object.
            Studen s1 = new Studen(101, "Renuka", "ECE");


            // 1. SERIALIZATION
            // Converts the Java object into bytes
            // and stores it in student.ser.

            ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("student.ser"));

            out.writeObject(s1);

            out.close();

            System.out.println("Serialization completed");


            // 2. DESERIALIZATION
            // Reads the bytes from student.ser
            // and converts them back into a Java object.

            ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("student.ser"));

            Studen s2 = (Studen) in.readObject();

            in.close();

            System.out.println("Deserialization completed");


            // Displaying the restored object details.
            System.out.println("\nStudent Details:");

            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);
            System.out.println("Department: " + s2.department);

        }
        catch (IOException | ClassNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
