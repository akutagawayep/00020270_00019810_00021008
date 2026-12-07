package notification;

import customer.Customer;

public class ConsoleChannel extends NotificationChannel {
    @Override
    public Notification createNotification(Customer customer, String message) {
        return new ConsoleNotification(message);
    }
}
