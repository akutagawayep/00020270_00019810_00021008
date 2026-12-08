package payment;

import java.util.Locale;

public abstract class WalletPayment implements PaymentStrategy{
    private String walletId;

    public WalletPayment(String walletId){
        this.walletId = walletId;
    }

    @Override
    public boolean pay(double amount){
        if (walletId == null) {
            System.out.println(" Payment declined: walled id is empty.");
            return false;
        }
        if (amount <= 0) {
            System.out.println(" Payment declined: amount is not enough.");
            return false;
        }
        System.out.println(" Paid " + String.format(Locale.US, "%.2f", amount) + " from wallet " + walletId + ".");
        return true;
    }
    @Override
    public String getMethodName(){
        return "Wallet";
    }
}
