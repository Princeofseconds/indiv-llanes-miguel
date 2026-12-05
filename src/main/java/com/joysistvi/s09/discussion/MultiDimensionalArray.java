package com.joysistvi.s09.discussion;

public class MultiDimensionalArray {
    public static void main(String[] args) {
        int[][] numbers = {{1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {2, 4, 6, 8, 10}};
        String[][] planets = {
                {"Mercury", "Mercury", "Mercury", "Mercury"},
                {"Mercury", "Mercury", "Mercury", "Mercury"}

        };

        // System.out.println(numbers[][]);
        System.out.println(numbers[0][1]);

        System.out.println();
        System.out.println("using For Loop");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(i);
        }
    }
}
