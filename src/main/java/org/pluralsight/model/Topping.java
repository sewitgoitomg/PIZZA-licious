package org.pluralsight.model;

public class Topping {

    private String name;
    private int quantity;


    public Topping(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        if (quantity > 1) {
            return name + " x" + quantity;
        } else {
            return name;


        }
    }
}