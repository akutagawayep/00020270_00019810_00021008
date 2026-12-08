package customization;

public enum Brand {
    BRAND_1("customization.Brand 1", 0.0),
    BRAND_2("customization.Brand 2", 20.0),
    BRAND_3("customization.Brand 3", 45.0);

    private final String label;
    private final double surcharge;

    Brand(String label, double surcharge) {
        this.label = label;
        this.surcharge = surcharge;
    }

    public String getLabel() {
        return label;
    }

    public double getSurcharge() {
        return surcharge;
    }
}