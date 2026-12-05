package com.joysistvi.s06.activity;

public class AgeCategorizer_Activity {
    public static void main(String[] args) {
        int age = 80;
        String category = "";

        String discount = ""; // only be used if the category is senior

        boolean hasSeniorID = true; // Extra variable used only by the nested if


        String AGE_CATEGORIZER_ACTIVITY = "                AGE CATEGORIZER ACTIVITY";
        String Design1 = "============================================================";


        if (age >= 0 && age <= 2) { // 0 - 2
            category = "Baby";
        } else if (age <= 12) { // 0 - 2
            category = "Child";
        } else if (age <= 19) { // 0 - 2
            category = "Teenager";
        } else if (age <= 29) { // 0 - 2
            category = "Young Adult";
        } else if (age <= 59) { // 0 - 2
            category = "Adult";
        } else if (age <= 100) { // 0 - 2
            category = "Senior";

            if (hasSeniorID) {                                          // Additional
                discount = "20% Senior Discount";                       // Additional
            }
            else {                                                      // Additional
                discount = "No discount (Senior ID is required)";       // Additional
            }
        } else {                                                        // Additional
            category = "Invalid Age";                                   // Additional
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






        if (category.equals("Senior")) { //if (category == equals("Senior"))
            System.out.println("Discount : " + discount);
        }

        System.out.println(Design1);
    }

}
