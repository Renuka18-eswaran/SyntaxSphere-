package com.vol3.beyondthebasics;

/*
 * MULTITHREADING IN JAVA
 *
 * Multithreading allows multiple threads to execute
 * different tasks concurrently within one program.
 *
 * TWO WAYS TO CREATE THREADS:
 * 1. Extending Thread class
 * 2. Implementing Runnable interface
 */

// METHOD 1: Extending Thread class
class Music extends Thread {

    public void run() {

        // Task performed by Music thread
        for (int i = 1; i <= 3; i++) {
            System.out.println("Playing Music: " + i);
        }
    }
}

// METHOD 2: Implementing Runnable interface
class Download implements Runnable {

    public void run() {

        // Task performed by Download thread
        for (int i = 1; i <= 3; i++) {
            System.out.println("Downloading File: " + i);
        }
    }
}

public class Multithreading {

    public static void main(String[] args) {

        // Creating object of Thread subclass
        Music t1 = new Music();

        // Creating object of Runnable class
        Download obj = new Download();

        // Passing Runnable object to Thread
        Thread t2 = new Thread(obj);

        // Setting thread names
        t1.setName("Music Thread");
        t2.setName("Download Thread");

        // Starting both threads
        t1.start();
        t2.start();
    }
}
