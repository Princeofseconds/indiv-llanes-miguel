package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {
    public static void main(String[] args) {
        int age = 24;
        String category = "";

        String AGE_CATEGORIZER_ACTIVITY = "                AGE CATEGORIZER ACTIVITY";
        String Design1 = "============================================================";


        if (age >= 0 && age <= 2) { // 0 - 2
            category = "Baby";
        } else if (age >= 3 && age <= 12) { // 0 - 2
            category = "Child";
        } else if (age >= 13 && age <= 19) { // 0 - 2
            category = "Teenager";
        } else if (age >= 20 && age <= 29) { // 0 - 2
            category = "Young Adult";
        } else if (age >= 30 && age <= 59) { // 0 - 2
            category = "Adult";
        } else if (age >= 60 && age <= 100) { // 0 - 2
            category = "Senior";
        } else {
            category = "Invalid Age";
        }

        // System.out.println("Category: " + category); //simple output for feedback

        System.out.println();
        System.out.println(Design1);
        System.out.println(AGE_CATEGORIZER_ACTIVITY);
        System.out.println(Design1);
        System.out.printf("Age      : %d", age);
        System.out.println();
        System.out.printf("Category : %s", category);
        System.out.println();
        System.out.println(Design1);


    }

}
