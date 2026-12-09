package order;

import customer.Customer;
import keyboard.Keyboard;
import payment.PaymentStrategy;

import java.util.Locale;

public class Order {
    private String orderId;
    private Customer customer;
    private Keyboard keyboard;
    private OrderStatus status;
    private PaymentStrategy paymentStrategy;




    public Order(Customer customer, Keyboard keyboard) {
        this.orderId = OrderNumberGenerator.getInstance().nextOrderId();
        this.customer = customer;
        this.keyboard = keyboard;
        this.status = OrderStatus.PENDING;
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public double getTotalPrice() {
        return keyboard.getPrice();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    private void requirePending(String action) {
        if (status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException("Cannot " + action + " order " + orderId + ": it is already " + status + ".");
        }
    }

    public void setPaymentStrategy(PaymentStrategy strategy) {
        requirePending("change the payment method of");
        this.paymentStrategy = strategy;
    }

    public boolean processPayment() {
        requirePending("pay for");
        if (paymentStrategy == null) {
            throw new InvalidOrderStateException("Order " + orderId + " has no payment method yet.");
        }
        return paymentStrategy.pay(getTotalPrice());
    }

    public String getSummary() {
        String payment = paymentStrategy == null ? "not chosen" : paymentStrategy.getMethodName();
        return "Order " + orderId + " for " + customer.getName() + "\n" +
                " Keyboard: " + keyboard.getDescription() + "\n" +
                " Total: $" + String.format(Locale.US, "%.2f", getTotalPrice()) + "\n" +
                " Payment: " + payment + "\n" +
                " Status: " + status;
    }

    public void place() {
        requirePending("place");
        status = OrderStatus.PLACED;
    }

    public void cancel() {
        requirePending("cancel");
        status = OrderStatus.CANCELLED;
    }


}
