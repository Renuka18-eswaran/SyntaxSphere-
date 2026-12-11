package com.vol3.beyondthebasics;

import java.io.*;

public class FileHandling{

    public static void main(String[] args) {

        // File Handling:
        // Creating, writing, reading, modifying
        // and deleting a file using Java.

        File file = new File("student.txt");

        try {

            // 1. CREATE FILE
            // createNewFile() creates a new file.
            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }


            // 2. WRITE DATA
            // FileWriter writes data into the file.
            // false means overwrite existing content.
            FileWriter writer = new FileWriter(file);

            writer.write("Name: Renuka\n");
            writer.write("Department: ECE\n");
            writer.write("College: AVS Engineering College");

            writer.close();

            System.out.println("\nData written successfully");


            // 3. READ DATA
            // FileReader reads characters from the file.
            // BufferedReader reads the content line by line.
            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;

            System.out.println("\nStudent Details:");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();


            // 4. MODIFY DATA
            // Read the existing content and replace ECE with CSE.
            // FileWriter with false overwrites the old content.
            StringBuilder data = new StringBuilder();

            reader = new BufferedReader(new FileReader(file));

            while ((line = reader.readLine()) != null) {
                data.append(line.replace("ECE", "CSE"));
                data.append("\n");
            }

            reader.close();

            writer = new FileWriter(file);
            writer.write(data.toString());
            writer.close();

            System.out.println("\nData modified successfully");

            // Display updated content
            System.out.println("\nUpdated Student Details:");

            reader = new BufferedReader(new FileReader(file));

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();


            // 5. DELETE FILE
            // delete() removes the file from the system.
            if (file.delete()) {
                System.out.println("\nFile deleted successfully");
            } else {
                System.out.println("\nUnable to delete file");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
