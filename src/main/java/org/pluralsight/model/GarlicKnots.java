package org.pluralsight.model;

public class GarlicKnots {

    private double PRICE_PER_ORDER = 1.50;

    private int quantity;


    public GarlicKnots(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1!");
        }
        this.quantity = quantity;
    }

    // Getter
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1!");
        }
        this.quantity = quantity;
    }

    // calculate total price
    public double getTotalPrice() {
        return PRICE_PER_ORDER * quantity;
    }

    @Override
    public String toString() {
        return "Garlic Knots x" + quantity + " - $" + String.format("%.2f", getTotalPrice());
    }
}
