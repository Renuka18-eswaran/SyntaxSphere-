package com.vol3.beyondthebasics;

/*
 * THREAD SYNCHRONIZATION IN JAVA
 *
 * Definition:
 * Synchronization allows only one thread at a time
 * to access a shared resource or synchronized code.
 *
 * Purpose:
 * 1. Prevent data inconsistency.
 * 2. Avoid race conditions.
 * 3. Protect shared resources.
 */

class BankAccount {

    int balance = 1000;

    // synchronized allows only one thread at a time
    // to execute this method on the same object
    synchronized void withdraw(int amount) {

        // Checking available balance
        if (balance >= amount) {

            System.out.println(
                Thread.currentThread().getName()
                + " is withdrawing " + amount
            );

            balance = balance - amount;

            System.out.println("Remaining Balance: " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
}

class Customer extends Thread {

    BankAccount account;

    // Passing the shared bank account object
    Customer(BankAccount account) {
        this.account = account;
    }

    public void run() {

        // Both threads try to withdraw money
        account.withdraw(700);
    }
}

public class Threadsynchronization {

    public static void main(String[] args) {

        // One shared bank account
        BankAccount account = new BankAccount();

        // Two customers share the same account
        Customer c1 = new Customer(account);
        Customer c2 = new Customer(account);

        c1.setName("Customer 1");
        c2.setName("Customer 2");

        // Start both threads
        c1.start();
        c2.start();
    }
}

