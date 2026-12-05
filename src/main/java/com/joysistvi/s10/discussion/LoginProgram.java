package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "johndoe@joysistvi.edu.ph";
        String registeredPassword = "Admin123";
        boolean isLoggedIn = false; // remembers if the login succeeded

        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.println("=== LOGIN ===");
            System.out.println("Attempt: " + attempt);
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                isLoggedIn = true;
                System.out.println();
                System.out.println("Login successful. Welcome to CodeGo");
                break; // stop the loop after successful login
            } else {
                System.out.println("Invalid email or password.");
            }
            System.out.println();
        }
        // This runs only after all 3 attempts failed
        if (!isLoggedIn) {
            System.out.println("Your account access has too many attempts. Exiting program.");
        }
        scanner.close();
    }
}

/*
        Program notes:

        Utilized : boolean for feedback for 3 attempts failed.
                 : for loop for counter of attempts.
                 : if-else statement for validating the user input.

        The code both validate the email and password first, before validation.

        The message is shown to user if they entered it correctly or not or they have too many attempts.
        The program can be exited this way.

 */