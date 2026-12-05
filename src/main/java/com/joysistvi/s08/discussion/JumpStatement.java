package com.joysistvi.s08.discussion;

public class JumpStatement {

    public static void main(String[] args) {
        // Mini-Activity: Print the first five positive even numbers


        for (int i = 1; i < 11; i++) {  // loop intends to remove numbers 1, 3, 5, 7, 9

            if (i == 1) {           // condition checks for number 1
                continue;
            }
            if (i == 3) {           // condition checks for number 3
                continue;
            }
            if (i == 5) {           // condition checks for number 5
                continue;
            }
            if (i == 7) {           // condition checks for number 7
                continue;
            }

            if (i == 9) {           // condition checks for number 9
                continue;
            }

            System.out.println(i);
        }
    }
}


//        for (int i = 1; i < 11; i++) {
//            // even numbers
//            if (i % 2 == 0) {
//                System.out.println(i);
//            }
//
//        }

//        for (int i = 0; i < 11; i++) {
//            // even numbers
//            if (i == 0 || i % 2 != 0) {
//                continue;
//            }
//            System.out.println(i);
//
//        }


//        for (int i = 2; i < 11; i+=2) {
//            // even numbers
//            System.out.println(i);
//
//        }

//        for (int i = 2; i < 11; i++) {
//            // even numbers
//            System.out.println(i++);
//
//        }


// continue -> skip the current iteration
//        for (int i = 0; i < 11; i++) {
//
//            if (i == 3) {
//                continue;
//            }
//
//            if (i == 6) {
//                continue;
//            }
//
//            if (i == 9) {
//                continue;
//            }
//
//            System.out.println(i);
//        }
// 3 6 9