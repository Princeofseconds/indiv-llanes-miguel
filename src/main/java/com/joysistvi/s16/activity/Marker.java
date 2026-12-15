package com.joysistvi.s16.activity;

// implements only Refillable (a marker has no click mechanism)
public class Marker extends Pen implements Refillable {

    private boolean permanent;

    public Marker(String brand, String color, double weightInGrams, boolean permanent) {
        super(brand, color, weightInGrams); // pass shared details to Pen
        this.permanent = permanent;
    }

    public boolean isPermanent() {
        return permanent;
    }

    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }

    @Override
    public void write() {
        System.out.println("Writing boldly with a marker.");
    }

    @Override
    public void refill() {
        System.out.println("Refilling the marker ink.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Removing the marker cap.");
    }

    // ternary operator: display Yes or No instead of true or false
    @Override
    public String toString() {
        return "Type: Marker\n"
                + super.toString() + "\n"
                + "Permanent: " + (permanent ? "Yes" : "No");
    }
}
