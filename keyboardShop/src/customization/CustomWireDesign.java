package customization;

import keyboard.Keyboard;

public class CustomWireDesign extends KeyboardDecorator {
    private static final double SURCHARGE = 9.99;

    public CustomWireDesign(Keyboard wrapped) {
        super(wrapped);
    }

    @Override
    public Customization getCustomizationType() {
        return Customization.CUSTOM_WIRE_DESIGN;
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