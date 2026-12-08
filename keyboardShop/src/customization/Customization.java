package customization;

public enum Customization {
    CUSTOM_KEYCAPS("Custom keycaps"),
    CUSTOM_BACKLIGHT("Custom keyboard backlight"),
    CUSTOM_WIRE_DESIGN("Custom wire design"),
    NONE("None");

    private String label;

    Customization(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
