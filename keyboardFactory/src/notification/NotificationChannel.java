package notification;

import customer.Customer;

public abstract class NotificationChannel {
    public abstract Notification createNotification(Customer customer, String message);

    public void notifyCustomer(Customer customer, String message) {
        Customer target = customer;
        if (target == null) {
            target = new Customer("Customer", "customer@example.com", "+998000000000");
        }
        Notification notification = createNotification(target, message);
        notification.send();
    }
}
