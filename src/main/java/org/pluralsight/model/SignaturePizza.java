package org.pluralsight.model;

public abstract class SignaturePizza extends Pizza {

    private String signatureName;

    protected SignaturePizza(PizzaBuilder builder, String signatureName) {
        super(builder);
        this.signatureName = signatureName;
    }

    public String getSignatureName() {
        return signatureName;
    }

    @Override
    public String toString() {
        String result = " " + signatureName + " (Signature Pizza)\n";
        result += super.toString();
        return result;
    }
}