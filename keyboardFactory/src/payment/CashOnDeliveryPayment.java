package payment;


import java.util.Locale;

public abstract class CashOnDeliveryPayment implements PaymentStrategy{

    public CashOnDeliveryPayment(){
    }

    @Override
    public boolean pay(double amount){
        System.out.println("  "+ String.format(Locale.US, "%.2f", amount)+" will be paid on cash to the courier.");
        return true;
    }
    @Override
    public String getMethodName(){
        return "Cash on delivery";
    }
}
