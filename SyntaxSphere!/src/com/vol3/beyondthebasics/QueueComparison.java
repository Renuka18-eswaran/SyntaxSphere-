package com.vol3.beyondthebasics;

import java.util.*;

public class QueueComparison {

    public static void main(String[] args) {

        // 1. Queue
    	// Queue is a collection that generally follows the FIFO (First In, First Out) principle.
    	// Elements are inserted at the rear and removed from the front.
    	// It allows processing elements in the order they are added.
        Queue<Integer> q = new LinkedList<>();

        q.offer(10);
        q.offer(20);
        q.offer(30);

        System.out.println("Queue: " + q);
        System.out.println("Queue poll: " + q.poll());
        System.out.println(q);


        // 2. Deque
     // Deque (Double Ended Queue) allows insertion and deletion at both ends.
     // Elements can be added and removed from the front or rear.
     // It can be used as both a Queue (FIFO) and a Stack (LIFO).
        Deque<Integer> dq = new LinkedList<>();

        dq.offerFirst(10);
        dq.offerLast(20);
        dq.offerFirst(5);

        System.out.println("Deque: " + dq);
        System.out.println("Remove first: " + dq.pollFirst());
        System.out.println("Remove last: " + dq.pollLast());
        System.out.println(dq);


        // 3. PriorityQueue
     // PriorityQueue stores elements based on their priority.
     // By default, it processes the smallest element first.
     // It does not guarantee insertion order.
     // It does not allow null elements.
     // Duplicate elements are allowed.
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(50);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        System.out.println("PriorityQueue: " + pq);
        System.out.println("Highest priority: " + pq.peek());
        System.out.println("Removed: " + pq.poll());
        System.out.println(pq);
    }
}