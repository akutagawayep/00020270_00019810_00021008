package com.keyboardshop;

public class EmailChannel extends NotificationChannel {
    @Override
    public Notification createNotification(Customer customer, String message) {
        return new EmailNotification(customer.getEmail(), message);
    }
}
