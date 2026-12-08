package stock;

import customization.KeyboardDecorator;
import customization.Customization;
import keyboard.Keyboard;
import keyboard.KeyboardType;

import java.util.HashMap;
import java.util.Map;

public class StockManager {
    private static StockManager instance;
    private Map<KeyboardType, Integer> keyboardStock;
    private Map<Customization, Integer> customizationStock;

    private StockManager() {
        keyboardStock = new HashMap<>();
        keyboardStock.put(KeyboardType.WIRELESS, 3);
        keyboardStock.put(KeyboardType.WIRED, 5);
        keyboardStock.put(KeyboardType.COMBINED, 2);

        customizationStock = new HashMap<>();
        customizationStock.put(Customization.CUSTOM_KEYCAPS, 4);
        customizationStock.put(Customization.CUSTOM_BACKLIGHT, 4);
        customizationStock.put(Customization.CUSTOM_WIRE_DESIGN, 3);
    }

    public static StockManager getInstance() {
        if (instance == null) {
            instance = new StockManager();
        }
        return instance;
    }

    public int getKeyboardStock(KeyboardType type) {
        Integer count = keyboardStock.get(type);
        if (count == null) {
            return 0;
        }
        return count;
    }

    public int getCustomizationStock(Customization customization) {
        if (customization == Customization.NONE) {
            return 999;
        }
        Integer count = customizationStock.get(customization);
        if (count == null) {
            return 0;
        }
        return count;
    }

    public boolean hasAnyKeyboardInStock() {
        for (Integer count : keyboardStock.values()) {
            if (count != null && count > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean reserveKeyboard(KeyboardType type) {
        int current = getKeyboardStock(type);
        if (current <= 0) {
            return false;
        }
        keyboardStock.put(type, current - 1);
        return true;
    }

    public void releaseKeyboard(KeyboardType type) {
        if (type != null && keyboardStock.containsKey(type)) {
            keyboardStock.put(type, getKeyboardStock(type) + 1);
        }
    }

    public boolean reserveCustomization(Customization customization) {
        if (customization == null || customization == Customization.NONE) {
            return true;
        }
        int current = getCustomizationStock(customization);
        if (current <= 0) {
            return false;
        }
        customizationStock.put(customization, current - 1);
        return true;
    }

    public void releaseCustomization(Customization customization) {
        if (customization != null && customization != Customization.NONE && customizationStock.containsKey(customization)) {
            customizationStock.put(customization, getCustomizationStock(customization) + 1);
        }
    }

    public void releaseKeyboardOrder(Keyboard keyboard) {
        if (keyboard == null) {
            return;
        }
        Keyboard current = keyboard;
        while (current instanceof KeyboardDecorator) {
            KeyboardDecorator decorator = (KeyboardDecorator) current;
            releaseCustomization(decorator.getCustomizationType());
            current = decorator.getWrapped();
        }
        releaseKeyboard(current.getType());
    }
}
