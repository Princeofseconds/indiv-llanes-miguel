package com.joysistvi.s07.discussion;

import java.util.Scanner;


public class DoWhileLoopStatement {
    public static void main(String[] args) {

        // Program that keeps showing the ATM Menu, until the user chooses to EXIT
        int choice;
        Scanner scanner = new Scanner(System.in);

        do{
            System.out.println("\n*** ATM MENU ***");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            String message = switch (choice) {
                case 1 -> "Check balance selected";
                case 2 -> "Withdraw selected";
                case 3 -> "Deposit selected";
                case 4 -> "Exiting..... Thank you.";
                default -> "Invalid Option";
            };
        } while (choice != 0);

    }

}
