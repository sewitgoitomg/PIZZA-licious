package org.pluralsight.Enum;

public enum CrustType {
    THIN("Thin"),
    REGULAR("Regular"),
    THICK("Thick"),
    CAULIFLOWER("Cauliflower");

    private final String display;


    CrustType(String display) {
        this.display = display;
    }

    @Override
    public String toString() {
        return display;
    }
}
