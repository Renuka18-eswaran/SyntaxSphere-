package com.vol3.beyondthebasics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Multithreading1{

    // SHARED RESOURCE
    static class BankAccount {

        int balance = 1000;

        // RACE CONDITION EXAMPLE
        // Without synchronized, two threads may
        // withdraw money using the same old balance.
        void withdraw(int amount) {

            if (balance >= amount) {

                try {
                    // Simulating a delay
                    Thread.sleep(100);
                }
                catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                balance = balance - amount;

                System.out.println(
                    Thread.currentThread().getName()
                    + " withdrew " + amount
                );
            }
        }

        // SYNCHRONIZED VERSION
        // Only one thread can withdraw at a time.
        synchronized void safeWithdraw(int amount) {

            if (balance >= amount) {

                balance = balance - amount;

                System.out.println(
                    Thread.currentThread().getName()
                    + " withdrew " + amount
                );
            }
        }
    }

    // DEADLOCK EXAMPLE
    static Object lock1 = new Object();
    static Object lock2 = new Object();

    static void deadlockExample() {

        Thread t1 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 1 holds Lock 1");

                synchronized (lock2) {
                    System.out.println("Thread 1 holds Lock 2");
                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized (lock2) {

                System.out.println("Thread 2 holds Lock 2");

                synchronized (lock1) {
                    System.out.println("Thread 2 holds Lock 1");
                }
            }
        });

        t1.start();
        t2.start();
    }

    public static void main(String[] args)
            throws InterruptedException {

        // --------------------------------
        // 1. RACE CONDITION
        // --------------------------------

        System.out.println("RACE CONDITION");

        BankAccount account = new BankAccount();

        Thread c1 = new Thread(() -> account.withdraw(700));
        Thread c2 = new Thread(() -> account.withdraw(700));

        c1.start();
        c2.start();

        // Wait for both threads to finish
        c1.join();
        c2.join();

        System.out.println(
            "Incorrect Final Balance: " + account.balance
        );

        // --------------------------------
        // 2. SYNCHRONIZATION SOLUTION
        // --------------------------------

        System.out.println("\nSYNCHRONIZATION");

        BankAccount safeAccount = new BankAccount();

        Thread c3 = new Thread(
            () -> safeAccount.safeWithdraw(700)
        );

        Thread c4 = new Thread(
            () -> safeAccount.safeWithdraw(700)
        );

        c3.start();
        c4.start();

        c3.join();
        c4.join();

        System.out.println(
            "Final Balance: " + safeAccount.balance
        );

        // --------------------------------
        // 3. DEADLOCK
        // --------------------------------

        System.out.println("\nDEADLOCK");

        // Demonstrates two threads waiting for
        // each other's locks.
        // This can leave the program stuck.
        // Uncomment only to test separately.
        // deadlockExample();

        // --------------------------------
        // 4. EXECUTOR FRAMEWORK
        // --------------------------------

        System.out.println("\nEXECUTOR FRAMEWORK");

        // Creating a thread pool with 2 threads
        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        // Submitting three tasks
        executor.submit(() ->
            System.out.println("Task 1: Playing Music")
        );

        executor.submit(() ->
            System.out.println("Task 2: Downloading File")
        );

        executor.submit(() ->
            System.out.println("Task 3: Writing Code")
        );

        // Stop accepting new tasks
        // Already submitted tasks will finish
        executor.shutdown();
    }
}

