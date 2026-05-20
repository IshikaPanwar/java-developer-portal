package com.example;

/**
 * Demonstrates basic array operations: creation, traversal, and finding max value.
 */
public class ArrayExample {

    public static void main(String[] args) {
        int[] numbers = {10, 25, 7, 42, 18};

        System.out.println("Array elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("  index " + i + " = " + numbers[i]);
        }

        int max = numbers[0];
        for (int value : numbers) {
            if (value > max) {
                max = value;
            }
        }
        System.out.println("Maximum value in array: " + max);
    }
}
