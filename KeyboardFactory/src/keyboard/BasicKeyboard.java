package keyboard;

public abstract class BasicKeyboard implements Keyboard {
    private KeyboardType type;
    private String description;
    private double basePrice;

    protected BasicKeyboard(KeyboardType type, String description, double basePrice) {
        this.type = type;
        this.description = description;
        this.basePrice = basePrice;
    }

    @Override
    public KeyboardType getType() {
        return type;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }
}