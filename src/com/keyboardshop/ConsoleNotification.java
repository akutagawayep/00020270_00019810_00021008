package com.keyboardshop;

public class ConsoleNotification implements Notification {
    private String message;

    public ConsoleNotification(String message) {
        if (message == null) {
            this.message = "";
        } else {
            this.message = message;
        }
    }

    @Override
    public void send() {
        System.out.println("\n[Console Notification] " + message);
    }
}
