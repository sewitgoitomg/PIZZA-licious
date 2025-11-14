package org.pluralsight.Enum;

public enum PizzaSize {
    PERSONAL_8("8\"", 8.50),
    MEDIUM_12("12\"", 12.00),
    LARGE_16("16\"", 16.50);

    private final String display;
    private final double basePrice;


    PizzaSize(String display, double basePrice) {
        this.display = display;
        this.basePrice = basePrice;
    }

    public String getDisplay() {
        return display;
    }
    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return display;
    }
}
