package customization;

import keyboard.Keyboard;
import keyboard.KeyboardType;

public abstract class KeyboardDecorator implements Keyboard {
    protected final Keyboard wrapped;

    protected KeyboardDecorator(Keyboard wrapped) {
        this.wrapped = wrapped;
    }

    public Keyboard getWrapped() {
        return wrapped;
    }

    public Customization getCustomizationType() {
        return Customization.NONE;
    }

    @Override
    public KeyboardType getType() {
        return wrapped.getType();
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice();
    }

    protected double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}