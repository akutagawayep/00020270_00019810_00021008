package notification;

import customer.Customer;

public class SmsChannel extends NotificationChannel {
    private ThirdPartySmsGateway gateway;

    public SmsChannel(ThirdPartySmsGateway gateway) {
        if (gateway == null) {
            this.gateway = new ThirdPartySmsGateway();
        } else {
            this.gateway = gateway;
        }
    }

    @Override
    public Notification createNotification(Customer customer, String message) {
        return new SmsNotificationAdapter(gateway, customer.getPhoneNumber(), message);
    }
}
