package com.joysistvi.s16.activity;

public interface Clickable {

    // variables in an interface are automatically public static final (constants)
    String CLICK_SOUND = "Click!";

    // methods in an interface are automatically public abstract
    void click();
}
