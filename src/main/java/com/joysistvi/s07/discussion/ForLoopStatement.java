package com.joysistvi.s07.discussion;

public class ForLoopStatement {
    public static void main(String[] args) {

        // Program that computes the sum of the two numbers from 1 to 10

        // Print numbers for 10 to 5
        for (int i = 10; i >= 5; i--){
            System.out.println(i);
        }

        // Print your name 50 times
        for (int i = 0; i < 50; i++) {
            System.out.println(i + 1 + ": Miguel");
        }

        int sum = 0; // variable that will store the sum
        // It starts at 0 is declared OUTSIDE the loop so it keeps its value
        // 11
        for (int i = 1; i < 11; i++){
                // Add the current value of i to the sum
                // sum = sum + 1;
                sum += i;
                // i = i -> sum = 1
                // i = 2 -> sum = 3
                // i = 3 -> sum = 6 ..... and so on
        }

        // This line is OUTSIDE the loop, so it runs only once, after the loop ends
        System.out.println("Sum: " + sum);
    }
}
