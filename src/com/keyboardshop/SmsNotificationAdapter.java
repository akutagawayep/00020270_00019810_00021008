package com.keyboardshop;

public class SmsNotificationAdapter implements Notification {
    private ThirdPartySmsGateway gateway;
    private String phoneNumber;
    private String message;

    public SmsNotificationAdapter(ThirdPartySmsGateway gateway, String phoneNumber, String message) {
        if (gateway == null) {
            this.gateway = new ThirdPartySmsGateway();
        } else {
            this.gateway = gateway;
        }

        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            this.phoneNumber = "+998000000000";
        } else {
            this.phoneNumber = phoneNumber.trim();
        }

        if (message == null) {
            this.message = "";
        } else {
            this.message = message;
        }
    }

    @Override
    public void send() {
        boolean sent = gateway.transmit(phoneNumber, message);
        if (!sent) {
            System.out.println("\n[SMS Notification] Could not deliver SMS. Message: " + message);
        }
    }
}
