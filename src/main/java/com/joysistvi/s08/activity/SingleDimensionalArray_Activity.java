package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {
    public static void main(String[] args) {

        // Program that stores 5 numbers, then displays their sum and average
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5]; // array that stores exactly 5 numbers

        System.out.println("=================================");

        // Ask the user for 5 numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println();
        System.out.println("=================================");
        System.out.println("          NUMBERS ENTERED");
        System.out.println("---------------------------------");

        // Display the numbers in the same order
        System.out.print("Numbers entered: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("=================================");

        int sum = 0; // stores the total of all numbers

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Use double so the decimal part of the average is shown
        double average = (double) sum / numbers.length;

        System.out.println();
        System.out.println("=================================");
        System.out.println("              RESULTS");
        System.out.println("---------------------------------");
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("=================================");

        // Optional stretch goal: highest and lowest number
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > highest) {         // current number replace variable highest if it's a higher number
                highest = numbers[i];
            }

            if (numbers[i] < lowest) {          // current number replace variable lowest if it's a lower number
                lowest = numbers[i];
            }
        }

        System.out.println();
        System.out.println("=================================");
        System.out.println("        HIGHEST AND LOWEST");
        System.out.println("---------------------------------");
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);
        System.out.println("=================================");
        System.out.println();

        scanner.close();
    }
}