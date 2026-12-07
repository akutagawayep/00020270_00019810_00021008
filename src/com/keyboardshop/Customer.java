package com.keyboardshop;

public class Customer {
    private String name;
    private String email;
    private String phoneNumber;

    public Customer(String name, String email, String phoneNumber) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Customer";
        } else {
            this.name = name.trim();
        }

        if (email == null || email.trim().isEmpty()) {
            this.email = "customer@example.com";
        } else {
            this.email = email.trim();
        }

        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            this.phoneNumber = "+998000000000";
        } else {
            this.phoneNumber = phoneNumber.trim();
        }
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
