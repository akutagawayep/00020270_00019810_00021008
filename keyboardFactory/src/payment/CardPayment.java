package payment;

import java.util.Locale;

import java.util.Locale;

public abstract class CardPayment implements PaymentStrategy {
    private String cardHolder;
    private String cardNumber;

    public CardPayment(String cardHolder, String cardNumber) {
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println(" Payment declined: the amount must be positive.");
            return false;
        }
        System.out.println(" Paid " + String.format(Locale.US, "%.2f", amount) + " by card of " + cardHolder + ".");
        return true;
    }

    @Override
    public String getMethodName(){
        return "Card";
    }
}
