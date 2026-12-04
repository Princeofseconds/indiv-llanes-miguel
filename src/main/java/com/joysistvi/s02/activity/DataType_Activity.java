package com.joysistvi.s02.activity;

public class DataType_Activity {
    public static void main(String[] args) {

        // Input
        String studentName = "Miguel R. Llanes II";
        char section = 'A';
        byte studentAge = 20;
        short yearLevel = 2;
        int enrollmentCount = 1500;
        long worldPopulation = 80000000;
        float bodyTemperature = 36.6F;
        String degreeCelsius = "°C";
        double exactPi = 3.14159265359;
        boolean isJavaFun = true;

        String DataType_Activity = "                JAVA DATA TYPES ACTIVITY";
        String Design1 = "============================================================";


        // Output
        System.out.println();
        System.out.println(Design1); // Design
        System.out.println(DataType_Activity);
        System.out.println(Design1);

        // Content " " +

        System.out.println("Student Name (String)             : " + studentName);
        System.out.println("Section (char)                    : " + section);
        System.out.println("Student Age (byte)                : " + studentAge);
        System.out.println("Year Level (short)                : " + yearLevel);
        System.out.println("Enrollment Count (int)            : " + enrollmentCount);
        System.out.println("World Population (long)           : " + worldPopulation);
        System.out.print("Body Temperature (float)          : " + bodyTemperature + " " + degreeCelsius);
        System.out.println();
        System.out.println("Exact Pi (double)                 : " + exactPi);
        System.out.println("Is Java Fun? (boolean)            : " + isJavaFun);

        System.out.println(Design1);    // Design
        System.out.println();

    }
}