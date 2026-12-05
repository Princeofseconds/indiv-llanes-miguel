package com.joysistvi.s07.discussion;

public class NestedForLoopStatement {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            for (int j = 1; j <= 5; j++) {
                System.out.println("\t" + j);
            }
        }

        System.out.println();
        System.out.println("Square Loop"); // square
        System.out.println();

        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("* ");
            }

            System.out.println(); // new line
        }

        System.out.println();
        System.out.println("Pyramid Loop");   // pyramid
        System.out.println();

        for (int row = 1; row <= 5; row++) {
            //                  1 <= 2
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }

            System.out.println(); // new line
        }
    }
}
