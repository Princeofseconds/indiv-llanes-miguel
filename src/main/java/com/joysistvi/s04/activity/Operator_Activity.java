package com.joysistvi.s04.activity;

public class Operator_Activity {
    public static void main(String[] args) {
        int age = 20;
        boolean hasValidID = true;
        boolean allowedToEnterEvent = age >= 18 && hasValidID;

        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean noClassesToday = isWeekend || isHoliday;

        int score = 82;
        String examResult = score >= 75 ? "Passed" : "Failed";

        int num = 45;
        int num2 = 12;
        int largerNumber = num > num2 ? num : num2;

        String AGE_CATEGORIZER_ACTIVITY = "              LOGICAL & TERNARY OPERATORS ACTIVITY";
        String Design1 = "============================================================";

        System.out.println(Design1);
        System.out.println(AGE_CATEGORIZER_ACTIVITY);
        System.out.println(Design1);
        System.out.println("Allowed to enter event : " + allowedToEnterEvent);
        System.out.println("No classes today       : " + noClassesToday);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largerNumber);
        System.out.println(Design1);
    }
}
