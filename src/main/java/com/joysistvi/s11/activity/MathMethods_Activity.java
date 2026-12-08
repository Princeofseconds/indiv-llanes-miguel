package com.joysistvi.s11.activity;

public class MathMethods_Activity {
    public static void main(String[] args) {

        // Real-world use: calculating differences, distances, or losses without caring about direction.
        // abs returns the positive distance of a number from zero
        System.out.println();
        System.out.println("1. abs returns the positive distance of a number from zero, useful for distances and differences");
        System.out.println("Math.abs(): " + Math.abs(-25));

        // Real-world use: finding the highest score, price, temperature, or number of users.
        // max returns the larger value between two numbers
        System.out.println();
        System.out.println("2. max returns the larger value, useful for highest scores or prices");
        System.out.println("Math.max(): " + Math.max(48, 72));

        // Real-world use: finding the cheapest price, lowest score, or minimum required value.
        // min returns the smaller value between two numbers
        System.out.println();
        System.out.println("3. min returns the smaller value, useful for lowest prices or minimum values");
        System.out.println("Math.min(): " + Math.min(48, 72));

        // Real-world use: computing growth, interest, area/volume formulas, and scientific calculations.
        // pow raises a number to a specified power, meaning 3 x 3 x 3 x 3.
        System.out.println();
        System.out.println("4. pow raises a number to a power, useful for growth and scientific formulas");
        System.out.println("Math.pow(): " + Math.pow(3, 4));

        // Real-world use: geometry, distance formulas, statistics, and game physics calculations.
        // sqrt returns the square root of a number, square root of 81
        System.out.println();
        System.out.println("5. sqrt returns the square root, useful for geometry and distance formulas");
        System.out.println("Math.sqrt(): " + Math.sqrt(81));

        // Real-world use: displaying scores, ratings, money values, or measurements in a simpler form.
        // round rounds a decimal to the nearest whole number, rounds 7.5 to the nearest whole number.
        System.out.println();
        System.out.println("6. round rounds to the nearest whole number, useful for ratings and measurements");
        System.out.println("Math.round(): " + Math.round(7.5));

        // Real-world use: calculating required pages, boxes, seats, or resources where partial amounts are not enough.
        // ceil rounds a decimal upward to the next whole number, rounds 7.2 upward to the next whole number.
        System.out.println();
        System.out.println("7. ceil rounds upward, useful when partial resources are not enough");
        System.out.println("Math.ceil(): " + Math.ceil(7.2));

        // Real-world use: counting complete items only, such as full boxes, finished levels, or whole units.
        // floor rounds a decimal downward to the previous whole number, rounds 7.8 downward to the previous whole number.
        System.out.println();
        System.out.println("8. floor rounds downward, useful when counting only complete items or units");
        System.out.println("Math.floor(): " + Math.floor(7.8));

        // Real-world use: games, random picks, simple simulations, testing, and shuffling values.
        // Returns a random decimal from 0.0 up to, but not including, 1.0.
        System.out.println();
        System.out.println("9. random returns a decimal from 0.0 up to but not including 1.0, useful for games and random picks");
        System.out.println("Math.random(): " + (int) (Math.random() * 55));

        // Real-world use: advanced finance, science, population growth, decay, and machine learning formulas.
        // exp raises Euler's number e to a specified power, raises Euler's number e to the power of 2.
        System.out.println();
        System.out.println("10. exp raises Euler's number e to a power, useful in finance, science, and growth formulas");
        System.out.println("Math.exp(): " + Math.exp(2));
    }
}