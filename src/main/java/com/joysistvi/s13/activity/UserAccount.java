package com.joysistvi.s13.activity;

public class UserAccount {

    // data hiding: private fields
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String password;

    // parameterized constructor: calls the setters so validation is applied
    public UserAccount(String firstName, String middleName, String lastName, String address, String email, String password) {
        this.setFirstName(firstName);
        this.setMiddleName(middleName);
        this.setLastName(lastName);
        this.setAddress(address);
        this.setEmail(email);
        this.setPassword(password);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        // simple validation: must contain @
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email format.");
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        // simple validation: must be longer than 8 characters
        if (password.length() > 8) {
            this.password = password;
        } else {
            System.out.println("Password must be longer than 8 characters.");
        }
    }

    // human-readable string representation of the account (password excluded)
    @Override
    public String toString() {
        return "=== Account Details ===" + "\n"
                + "Full Name: " + firstName + " " + middleName + " " + lastName + "\n"
                + "Email: " + email + "\n"
                + "Address: " + address;
    }
}
