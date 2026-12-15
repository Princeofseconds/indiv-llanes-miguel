package com.joysistvi.s15.activity;

public class Main {

    public static void main(String[] args) {

        // Pen reference, but each object keeps its own actual class
        Pen pen = new Pen("Generic", "Blue", 18.0);
        Pen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Pen marker = new Marker("Pentel", "Red", 35.0, true);
        Pen pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("=== Pen ===");
        testPen(pen);

        System.out.println();
        System.out.println("=== Ballpen ===");
        testPen(ballpen);

        System.out.println();
        System.out.println("=== Marker ===");
        testPen(marker);

        System.out.println();
        System.out.println("=== Pencil ===");
        testPen(pencil);

        System.out.println();
        System.out.println("=== Overloading ===");
        // overloaded methods are inherited from Pen, chosen by the arguments passed
        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    // runtime polymorphism: the object's actual class decides which version runs
    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.refill();
        pen.prepareToWrite();
    }
}
