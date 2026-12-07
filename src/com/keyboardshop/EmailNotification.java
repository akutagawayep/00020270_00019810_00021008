package com.keyboardshop;

public class EmailNotification implements Notification {
    private String emailAddress;
    private String message;

    public EmailNotification(String emailAddress, String message) {
        if (emailAddress == null || emailAddress.trim().isEmpty()) {
            this.emailAddress = "customer@example.com";
        } else {
            this.emailAddress = emailAddress.trim();
        }

        if (message == null) {
            this.message = "";
        } else {
            this.message = message;
        }
    }

    @Override
    public void send() {
        System.out.println("\n[Email Notification to " + emailAddress + "] " + message);
    }
}
