package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {
    public static void main(String[] args) {

        // Program that displays multiplication tables from 1 to 10

        for (int table = 1; table <= 10; table++) {
            System.out.println();
            System.out.println("=========================================");
            System.out.println("        Multiplication Table of " + table);
            System.out.println("-----------------------------------------");

            // Inner loop prints the multipliers for the current table
            for (int multiplier = 1; multiplier <= 10; multiplier++) {
                int product = table * multiplier;
                System.out.println(table + " x " + multiplier + " = " + product);
            }

            System.out.println("=========================================");
            System.out.println(); // new line after each table
        }
    }
}
