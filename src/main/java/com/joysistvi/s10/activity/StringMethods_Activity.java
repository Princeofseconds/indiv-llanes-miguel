package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {
    public static void main(String[] args) {

        String text = "CodeGo Java Programming";

        System.out.println();

        System.out.println();
        // Checks if the word "Java" exists inside the text
        System.out.println("1. Checks if the word \"Java\" exists inside the text");
        System.out.println("contains(): " + text.contains("Java"));

        System.out.println();
        // Checks if the text ends with the word "Programming"
        System.out.println("2. Checks if the text ends with the word \"Programming\"");
        System.out.println("endsWith(): " + text.endsWith("Programming"));

        System.out.println();
        // Checks if the text begins with the word "CodeGo"
        System.out.println("3. Checks if the text begins with the word \"CodeGo\"");
        System.out.println("startsWith(): " + text.startsWith("CodeGo"));

        System.out.println();
        // Finds the first position of the word "Java"
        System.out.println("4. Finds the first position of the word \"Java\"");
        System.out.println("indexOf(): " + text.indexOf("Java"));

        System.out.println();
        // Removes extra spaces from the beginning and end of the text
        System.out.println("5. Removes extra spaces from the beginning and end of the text");
        System.out.println("trim(): " + "  CodeGo Java Programming  ".trim());

        System.out.println();
        // Replaces the word "Java" with "C++"
        System.out.println("6. Replaces the word \"Java\" with \"C++\"");
        System.out.println("replace(): " + text.replace("Java", "C++"));

        System.out.println();
        // Converts the text into individual characters stored in an array
        System.out.println("7. Converts the text into individual characters stored in an array");
        System.out.println("toCharArray(): " + Arrays.toString("CodeGo".toCharArray()));

        System.out.println();
        // Converts the number 42 into a String value
        System.out.println("8. Converts the number 42 into a String value");
        System.out.println("valueOf(): " + 42);

        System.out.println();
        // toUpperCase converts letters to uppercase
        System.out.println("9. toUpperCase converts letters to uppercase");
        System.out.println("toUpperCase(): " + text.toUpperCase());

        System.out.println();
        // toLowerCase converts letters to lowercase
        System.out.println("10. toLowerCase converts letters to lowercase");
        System.out.println("toLowerCase(): " + text.toLowerCase());

        System.out.println();
        // split divides the String using a regular expression
        System.out.println("11. split divides the String using a regular expression");
        String[] words = text.split(" ");
        System.out.println("split(\" \"): " + Arrays.toString(words));

        System.out.println();
        // split with limit controls the maximum number of resulting parts
        System.out.println("12. split with limit controls the maximum number of resulting parts");
        String[] limitedWords = "a,b,c,d".split(",", 2);
        System.out.println("split(\",\", 2): " + Arrays.toString(limitedWords));

        System.out.println();
        // equals compares the exact characters and capitalization
        System.out.println("13. equals compares the exact characters and capitalization");
        System.out.println("equals(): " + text.equals("Hello Java"));

        System.out.println();
        // equalsIgnoreCase compares text without caring about capitalization
        System.out.println("14. equalsIgnoreCase compares text without caring about capitalization");
        System.out.println("equalsIgnoreCase(): " + text.equalsIgnoreCase("hello java"));

        System.out.println();
        // contentEquals compares the String with another character sequence
        System.out.println("15. contentEquals compares the String with another character sequence");
        System.out.println("contentEquals(StringBuffer): " + text.contentEquals(new StringBuffer("Hello Java")));
        System.out.println("contentEquals(CharSequence): " + text.contentEquals("Hello Java"));

        System.out.println();
        // compareTo returns 0 if equal, negative if before, positive if after
        System.out.println("16. compareTo returns 0 if equal, negative if before, positive if after");
        System.out.println("compareTo(): " + "apple".compareTo("banana"));
        System.out.println("compareTo() equal example: " + "apple".compareTo("apple"));

        System.out.println();
        // compareToIgnoreCase compares alphabetically without caring about capitalization
        System.out.println("17. compareToIgnoreCase compares alphabetically without caring about capitalization");
        System.out.println("compareToIgnoreCase(): " + "apple".compareToIgnoreCase("APPLE"));

        System.out.println();
    }
}
