package order;

public class Order {
    private String orderId;
    private String customer;
    private String keyboard;
    private boolean status;
    private String paymentStrategy;


//    private Customer customer;
//    private Keyboard keyboard;
//    private OrderStatus status;
//    private PaymentStrategy paymentStrategy;


    public Order(String customer, String keyboard) {
        this.orderId = orderId;
        this.customer = customer;
        this.keyboard = keyboard;
        this.status = status;
        this.paymentStrategy = paymentStrategy;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getKeyboard() {
        return keyboard;
    }

    public double getTotalPrice() {
        return 0;
    }

    public boolean isStatus() {
        return status;
    }

    public String getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(String paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean processPayment() {
        return true;
    }



//    public void setPaymentStrategy(String paymentStrategy) {
//        this.paymentStrategy = paymentStrategy;
//    }
//    public void setPaymentStrategy(String paymentStrategy) {
//        this.paymentStrategy = paymentStrategy;
//    }


}
