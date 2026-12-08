package customization;

import keyboard.Keyboard;

public class CustomBacklight extends KeyboardDecorator {
    private static final double SURCHARGE = 14.99;

    public CustomBacklight(Keyboard wrapped) {
        super(wrapped);
    }

    @Override
    public Customization getCustomizationType() {
        return Customization.CUSTOM_BACKLIGHT;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + " + getCustomizationType().getLabel();
    }

    @Override
    public double getPrice() {
        return roundToTwoDecimals(wrapped.getPrice() + SURCHARGE);
    }
}