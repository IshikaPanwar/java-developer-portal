package com.example;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Queue follows First-In-First-Out (FIFO) order.
 * Elements are added at the rear and removed from the front.
 */
public class QueueExample {

    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();

        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");

        System.out.println("Front of queue (peek): " + queue.peek());
        System.out.println("Dequeued: " + queue.poll());
        System.out.println("Dequeued: " + queue.poll());
        System.out.println("Next in line: " + queue.peek());
    }
}
