package keyboard;
import customization.*;

public class KeyboardFactory {
    private KeyboardFactory() {
    }

    public static Keyboard createKeyboard(KeyboardType type) {
        return switch (type) {
            case WIRED -> new WiredKeyboard();
            case WIRELESS -> new WirelessKeyboard();
            case COMBINED -> new CombinedKeyboard();
        };
    }

    public static boolean isCompatible(Keyboard keyboard, Customization customization) {
        if (customization == Customization.NONE) {
            return true;
        }

        if (customization == Customization.CUSTOM_WIRE_DESIGN
                && keyboard.getType() == KeyboardType.WIRELESS) {
            return false;
        }

        // Check every decorator, since a matching one may be underneath another.
        Keyboard current = keyboard;
        while (current instanceof KeyboardDecorator) {
            KeyboardDecorator decorator = (KeyboardDecorator) current;
            if (decorator.getCustomizationType() == customization) {
                return false;
            }
            current = decorator.getWrapped();
        }

        return true;
    }

    public static Keyboard addCustomization(Keyboard keyboard, Customization customization) {
        if (!isCompatible(keyboard, customization)) {
            throw new IllegalArgumentException(
                    "Cannot add " + customization.getLabel() + " to " + keyboard.getDescription());
        }

        return switch (customization) {
            case Customization.CUSTOM_KEYCAPS -> new CustomKeycaps(keyboard);
            case Customization.CUSTOM_BACKLIGHT -> new CustomBacklight(keyboard);
            case Customization.CUSTOM_WIRE_DESIGN -> new CustomWireDesign(keyboard);
            case Customization.NONE -> keyboard;
        };
    }

    public static Keyboard addBrand(Keyboard keyboard, Brand brand) {
        return new BrandDecorator(keyboard, brand.getLabel(), brand.getSurcharge());
    }
}