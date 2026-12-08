package customization;

import keyboard.Keyboard;

public class CustomKeycaps extends KeyboardDecorator {
    private static final double SURCHARGE = 19.99;

    public CustomKeycaps(Keyboard wrapped) {
        super(wrapped);
    }

    @Override
    public Customization getCustomizationType() {
        return Customization.CUSTOM_KEYCAPS;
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