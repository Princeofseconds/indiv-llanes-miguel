package com.joysistvi.s16.activity;

public class Main {

    public static void main(String[] args) {

        // Pen is abstract, so "new Pen(...)" is a compile error:
        // an abstract class cannot be instantiated directly, only its child classes can

        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Marker marker = new Marker("Pentel", "Red", 35.0, true);
        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("=== testPen(): Ballpen ===");
        testPen(ballpen);

        System.out.println();
        System.out.println("=== testPen(): Marker ===");
        testPen(marker);

        System.out.println();
        System.out.println("=== testPen(): Pencil ===");
        testPen(pencil);

        System.out.println();
        System.out.println("=== testRefillable() ===");
        testRefillable(ballpen);
        testRefillable(marker);
        testRefillable(pencil);

        System.out.println();
        System.out.println("=== testClickable() ===");
        testClickable(ballpen);
        // Marker and Pencil cannot be passed here: they do not implement Clickable,
        // so testClickable(marker) or testClickable(pencil) would cause a compile-time error

        System.out.println();
        System.out.println("=== Overloaded write() methods ===");
        // overloaded methods are declared in Pen and inherited by Ballpen
        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    // accepts any Pen: the object's actual class decides which version runs
    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    // accepts any object that implements the Refillable interface
    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    // accepts any object that implements the Clickable interface
    public static void testClickable(Clickable clickable) {
        clickable.click();
    }
}
