package com.joysistvi.s11.discussion;

public class AtmMenuMethod {
    public static void main(String[] args) {

        displayMenu();


        // Situation:                                   Use
        // Display menu, header, or receipt             void
        // Print a message                              void
        // Compute a value                              return
    }

    static void displayMenu() {
        System.out.println("*** ATM MENU ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");
    }

    static void displayReceipt(String buyer, double amount) {
        System.out.println("=================================");
        System.out.println("              RECEIPT            ");
        System.out.println("=================================");
        System.out.println("Buyer: " + buyer);
        System.out.println("Amount " + amount);

    }

    static void displayAccess() {
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")) {
            System.out.println("Full access: manage users and activities");
        } else {
            System.out.println("Limited access only.");
        }
    }

    static String getAccess() {
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")) {
            return "Full access: manage users and activities";
        } else {
            return "Limited access only.";
        }
    }
}

