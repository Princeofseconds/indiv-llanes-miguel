package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {
    public static void main(String[] args) {

        // Program that displays one multiplication table chosen by the user
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.print("Enter multiplication table number: ");
        int number = scanner.nextInt();

        System.out.println();
        System.out.println("=========================================");
        System.out.println("        Multiplication Table of " + number);
        System.out.println("-----------------------------------------");

        for (int i = 1; i <= 10; i++) {
            int product = number * i; // stores the answer for this row
            System.out.println(number + " x " + i + " = " + product);
        }

        System.out.println();
        System.out.println("=========================================");

        scanner.close();
    }
}
