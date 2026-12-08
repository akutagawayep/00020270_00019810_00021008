package customization;

import keyboard.Keyboard;

public class BrandDecorator extends KeyboardDecorator {
    private final String brandName;
    private final double surcharge;

    public BrandDecorator(Keyboard wrapped, String brandName, double surcharge) {
        super(wrapped);
        this.brandName = brandName;
        this.surcharge = surcharge;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + " + brandName;
    }

    @Override
    public double getPrice() {
        return roundToTwoDecimals(wrapped.getPrice() + surcharge);
    }
}