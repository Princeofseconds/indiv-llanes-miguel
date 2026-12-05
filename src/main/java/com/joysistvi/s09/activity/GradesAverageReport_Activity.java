package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {
    public static void main(String[] args) {

        // Program that reads student grades and displays a bordered Grades Report
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline before using nextLine

        String[] subjects = new String[numberOfSubjects];
        String[] studentNames = new String[numberOfStudents];
        int[][] grades = new int[numberOfStudents][numberOfSubjects];
        double[] averages = new double[numberOfStudents];

        System.out.println();
        System.out.println("Enter subject names:");

        // Store every subject name in a one-dimensional array
        for (int subjectIndex = 0; subjectIndex < subjects.length; subjectIndex++) {
            System.out.print("Subject " + (subjectIndex + 1) + ": ");
            subjects[subjectIndex] = scanner.nextLine();
        }

        System.out.println();

        // Outer loop handles students, inner loop handles subjects
        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            System.out.print("Name of Student " + (studentIndex + 1) + ": ");
            studentNames[studentIndex] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");

            int total = 0; // stores the grade total of the current student

            for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
                System.out.print(subjects[subjectIndex] + ": ");
                grades[studentIndex][subjectIndex] = scanner.nextInt();
                total += grades[studentIndex][subjectIndex];
            }

            scanner.nextLine(); // prepare for the next student's name
            averages[studentIndex] = (double) total / numberOfSubjects;

            System.out.println();
        }

        // Compute the full width of the table
        int tableWidth = 30 + (15 * numberOfSubjects);

        // Print a straight dynamic design using equal signs
        for (int designIndex = 0; designIndex < tableWidth; designIndex++) {
            System.out.print("=");
        }
        System.out.println();

        System.out.println("Grades Report");

        for (int designIndex = 0; designIndex < tableWidth; designIndex++) {
            System.out.print("=");
        }
        System.out.println();

        /*
         * Border widths used by the table.
         *
         * The student column uses %-15s, so its content width is 15.
         * Adding one space on the left and right makes the border width 17.
         *
         * Each subject column uses %-12s or %-12d, so its content width is 12.
         * Adding one space on the left and right makes the border width 14.
         *
         * The average column uses %-8s or %-8.2f, so its content width is 8.
         * Adding one space on the left and right makes the border width 10.
         */
        int studentBorderWidth = 17;
        int subjectBorderWidth = 14;
        int averageBorderWidth = 10;

        // Print the top border: +----------------+----------------+----------+
        System.out.print("+");
        for (int dashIndex = 0; dashIndex < studentBorderWidth; dashIndex++) {
            System.out.print("-");
        }

        for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
            System.out.print("+");
            for (int dashIndex = 0; dashIndex < subjectBorderWidth; dashIndex++) {
                System.out.print("-");
            }
        }

        System.out.print("+");
        for (int dashIndex = 0; dashIndex < averageBorderWidth; dashIndex++) {
            System.out.print("-");
        }
        System.out.println("+");

        // Print the table header with | on both ends
        System.out.printf("| %-15s ", "Student");
        for (int subjectIndex = 0; subjectIndex < subjects.length; subjectIndex++) {
            System.out.printf("| %-12s ", subjects[subjectIndex]);
        }
        System.out.printf("| %-8s |%n", "Average");

        // Print the border below the header
        System.out.print("+");
        for (int dashIndex = 0; dashIndex < studentBorderWidth; dashIndex++) {
            System.out.print("-");
        }

        for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
            System.out.print("+");
            for (int dashIndex = 0; dashIndex < subjectBorderWidth; dashIndex++) {
                System.out.print("-");
            }
        }

        System.out.print("+");
        for (int dashIndex = 0; dashIndex < averageBorderWidth; dashIndex++) {
            System.out.print("-");
        }
        System.out.println("+");

        // Print one row for every student
        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            System.out.printf("| %-15s ", studentNames[studentIndex]);

            // Print every grade in the current student's row
            for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
                System.out.printf("| %-12d ", grades[studentIndex][subjectIndex]);
            }

            // %.2f displays exactly two digits after the decimal point
            System.out.printf("| %-8.2f |%n", averages[studentIndex]);
        }

        // Print the bottom border
        System.out.print("+");
        for (int dashIndex = 0; dashIndex < studentBorderWidth; dashIndex++) {
            System.out.print("-");
        }

        for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
            System.out.print("+");
            for (int dashIndex = 0; dashIndex < subjectBorderWidth; dashIndex++) {
                System.out.print("-");
            }
        }

        System.out.print("+");
        for (int dashIndex = 0; dashIndex < averageBorderWidth; dashIndex++) {
            System.out.print("-");
        }
        System.out.println("+");

        scanner.close();
    }
}

/*
 * PROGRAMMER NOTES
 * ================
 *
 * 1. ARRAY PURPOSES
 *
 * subjects
 * - one-dimensional array
 * - stores the names of the subjects
 *
 * studentNames
 * - one-dimensional array
 * - stores the names of the students
 *
 * grades
 * - two-dimensional array
 * - rows represent students
 * - columns represent subjects
 * - grades[studentIndex][subjectIndex] means:
 *   "the grade of this student in this subject"
 *
 * averages
 * - one-dimensional array
 * - stores one average for every student
 *
 *
 * 2. WHY scanner.nextLine() IS USED AFTER nextInt()
 *
 * nextInt() reads the number but leaves the Enter/newline character behind.
 * If nextLine() is used immediately afterward, it may read that leftover
 * newline instead of the actual text input.
 *
 * This line removes that leftover newline:
 * scanner.nextLine();
 *
 *
 * 3. WHY THERE ARE NESTED LOOPS
 *
 * The outer loop chooses the student.
 * The inner loop chooses the subject.
 *
 * Meaning:
 * - finish all subject grades for student 1
 * - then move to student 2
 * - repeat until all students are complete
 *
 *
 * 4. HOW THE AVERAGE IS COMPUTED
 *
 * total starts at 0 for every student.
 * Every subject grade is added to total.
 * After the inner loop ends, the total is divided by numberOfSubjects.
 *
 * (double) is used so the division can produce decimal values.
 * Without it, int divided by int removes the decimal part.
 *
 *
 * 5. HOW printf FORMATTING WORKS HERE
 *
 * %-15s
 * - s means String
 * - 15 means use at least 15 characters of width
 * - the minus sign means align the text to the left
 *
 * %-12d
 * - d means integer
 * - 12 means use at least 12 characters of width
 *
 * %-8.2f
 * - f means decimal/floating-point number
 * - .2 means exactly two digits after the decimal point
 * - 8 means use at least 8 characters of width
 *
 *
 * 6. HOW THE OPTIONAL BORDER DESIGN WORKS
 *
 * Every vertical line uses this pattern:
 *
 * | space + content width + space |
 *
 * Because of that:
 * - student column content width is 15, so border width is 17
 * - subject column content width is 12, so border width is 14
 * - average column content width is 8, so border width is 10
 *
 * The border printing follows this pattern:
 *
 * + then dashes for student column
 * + then dashes for every subject column
 * + then dashes for average column
 * final + at the end
 *
 * Example with one subject:
 * +-----------------+----------------+----------+
 *
 *
 * 7. WHY THE BORDER CODE USES LOOPS
 *
 * The number of subjects is not fixed.
 * A loop is needed so the border adds one section for every subject.
 *
 * This is why the border cannot simply be one hard-coded println.
 * A hard-coded border would only match a specific number of subjects.
 *
 *
 * 8. OPTIONAL IMPROVEMENT FOR LATER
 *
 * The border-printing code is repeated three times.
 * Later, when methods are discussed, this repeated code can be placed inside
 * one reusable method. For now, repetition is kept because it follows the
 * beginner loop-based lessons.
 */
