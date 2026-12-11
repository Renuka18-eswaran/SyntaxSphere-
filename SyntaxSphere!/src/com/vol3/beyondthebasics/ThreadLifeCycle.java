package com.vol3.beyondthebasics;

/*
 * THREAD LIFE CYCLE IN JAVA
 *
 * Java has 6 thread states:
 *
 * 1. NEW            - Object created, not started.
 * 2. RUNNABLE       - Ready or executing.
 * 3. BLOCKED        - Waiting to acquire a lock.
 * 4. WAITING        - Waiting for another thread's action.
 * 5. TIMED_WAITING  - Waiting for a specified time.
 * 6. TERMINATED     - Execution completed.
 */

class MyThread extends Thread {

    public void run() {

        System.out.println("Thread is running");

        try {

            // Pauses the current thread for 2 seconds
            // During this time, state is TIMED_WAITING
            Thread.sleep(6000);

        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Thread task completed");
    }
}

public class  ThreadLifeCycle{

    public static void main(String[] args) {

        // Creating a thread object
        MyThread t = new MyThread();

        // 1. NEW STATE
        // Thread is created but not started
        System.out.println("State: " + t.getState());

        // Starting the thread
        t.start();

        try {

            // Main thread waits until t completes
            // The main thread enters WAITING state
            t.join();

        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        // 2. TERMINATED STATE
        // Thread has completed its execution
        System.out.println("State: " + t.getState());
    }
}

