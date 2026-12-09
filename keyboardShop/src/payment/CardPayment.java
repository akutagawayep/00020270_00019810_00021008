package payment;

import java.util.Locale;

public class CardPayment implements PaymentStrategy {
    private String cardHolder;
    private String cardNumber;

    public CardPayment(String cardHolder, String cardNumber) {
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (cardHolder == null || cardHolder.trim().isEmpty()) {
            System.out.println(" Payment declined: card holder name cannot be empty.");
            return false;
        }
        if (cardNumber == null || cardNumber.trim().isEmpty()) {
            System.out.println(" Payment declined: card number cannot be empty.");
            return false;
        }
        if (amount <= 0) {
            System.out.println(" Payment declined: the amount must be positive.");
            return false;
        }
        System.out.println(" Paid $" + String.format(Locale.US, "%.2f", amount) + " by card of " + cardHolder.trim() + ".");
        return true;
    }

    @Override
    public String getMethodName(){
        return "Card";
    }
}
