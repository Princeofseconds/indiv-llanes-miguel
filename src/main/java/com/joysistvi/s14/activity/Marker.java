package com.joysistvi.s14.activity;

// Child / Sub Class of Pen
public class Marker extends Pen {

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

    // ternary operator: display Yes or No instead of true or false
    @Override
    public String toString() {
        return "Type: Marker\n"
                + super.toString() + "\n"
                + "Permanent: " + (permanent ? "Yes" : "No");
    }
}
