// Java program to use multiplyExact() for multiplying large numbers. Throws ArithmeticException if  multiplication
// causes overflow

package com.mymath;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Mutiplacation of two integers
        int int_number = Math.multiplyExact(12345, 7890);

        // Printing int_number to console
        System.out.println(int_number); // Output: 97402050

        // Mutiplacation of two longs
        long long_number = Math.multiplyExact(12345L, 7890L);

        // Printing long_number to console
        System.out.println(long_number); // Output: 97402050
    }
}