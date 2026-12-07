package keyboard;

public class WiredKeyboard extends BasicKeyboard {
    private static final double BASE_PRICE = 39.99;

    public WiredKeyboard() {
        super(KeyboardType.WIRED, "Wired", BASE_PRICE);
    }
}
