package payment;

import java.util.Locale;

public class WalletPayment implements PaymentStrategy{
    private String walletId;

    public WalletPayment(String walletId){
        this.walletId = walletId;
    }

    @Override
    public boolean pay(double amount){
        if (walletId == null || walletId.trim().isEmpty()) {
            System.out.println(" Payment declined: wallet ID cannot be empty.");
            return false;
        }
        if (amount <= 0) {
            System.out.println(" Payment declined: the amount must be positive.");
            return false;
        }
        System.out.println(" Paid $" + String.format(Locale.US, "%.2f", amount) + " from wallet " + walletId.trim() + ".");
        return true;
    }
    @Override
    public String getMethodName(){
        return "Wallet";
    }
}
