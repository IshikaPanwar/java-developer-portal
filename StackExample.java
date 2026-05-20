package com.example;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stack follows Last-In-First-Out (LIFO) order.
 * This example uses push, pop, and peek operations.
 */
public class StackExample {

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(100);
        stack.push(200);
        stack.push(300);

        System.out.println("Top of stack (peek): " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Remaining top: " + stack.peek());
    }
}
