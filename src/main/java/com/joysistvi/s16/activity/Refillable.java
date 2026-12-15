package com.joysistvi.s16.activity;

public interface Refillable {

    // variables in an interface are automatically public static final (constants)
    int MAX_REFILLS = 5;

    // methods in an interface are automatically public abstract
    void refill();
}
