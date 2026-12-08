package keyboard;

public enum KeyboardType {
    WIRELESS("Wireless"),
    WIRED("Wired"),
    COMBINED("Combined");

    private String label;

    KeyboardType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}