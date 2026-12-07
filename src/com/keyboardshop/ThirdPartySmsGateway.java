package com.keyboardshop;

public class ThirdPartySmsGateway {
    public ThirdPartySmsGateway() {
    }

    public boolean transmit(String phoneNumber, String payload) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return false;
        }
        String text = (payload == null) ? "" : payload;
        System.out.println("\n[SMS Notification to " + phoneNumber.trim() + "] " + text);
        return true;
    }
}
