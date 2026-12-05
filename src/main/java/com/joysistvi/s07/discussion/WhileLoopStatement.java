package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class WhileLoopStatement {
    public static void main(String[] args) {


        // Guessing Game
        Scanner scanner = new Scanner(System.in);
        int secret = 12;

        int tries = 0;

        // FLAG Variable:
        boolean isCorrect = false;

        while (!isCorrect) {

            System.out.println("Guess the number: ");
            int guess = scanner.nextInt();
            tries++;

            if (guess == secret) {
                isCorrect = true;
            } else if (guess <= secret) {
                System.out.println("Too Low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
        }

        System.out.println("Correct! You guessed it in " + tries + " tries.");
        scanner.close();

    }
}


// syntax

        /*
            while (condition) {
                statement / body of the loop
            }
         */

// Print numbers from 1 - 10


        /*
        int i = 1;

        while (i <= 10) {
            System.out.println("i : " + i);
            i++;
        }
        */


        /*

        int count = 0;

        while(true) {
            System.out.println(count + "Miguel");
            count++;

            if (count > 10) {
                break; // break/stop the loop immediately
            }
        }
        */