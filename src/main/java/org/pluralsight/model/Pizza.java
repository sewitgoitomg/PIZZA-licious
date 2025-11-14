package org.pluralsight.model;

import org.pluralsight.Enum.CrustType;
import org.pluralsight.Enum.PizzaSize;

import java.util.ArrayList;
import java.util.List;


public class Pizza {
    private PizzaSize size;
    private CrustType crustType;
    private List<String> regularToppings;
    private List<Topping> meats;
    private List<Topping> cheeses;
    private List<String> sauces;

    private boolean stuffedCrust;


    Pizza(PizzaBuilder b) {
       this.size = b.getSize();
       this.crustType = b.getCrustType();
       this.meats = new ArrayList<>(b.getMeats());
       this.cheeses = new ArrayList<>(b.getCheeses());
        this.regularToppings = new ArrayList<>(b.getRegularToppings());
        this.sauces = new ArrayList<>(b.getSauces());
       this.stuffedCrust = b.isStuffedCrust();

    }

    public PizzaSize getSize() {
        return size;
    }

    public CrustType getCrustType() {
        return crustType;
    }

    public List<String> getRegularToppings() {
        return new ArrayList<>(regularToppings);
    }

    public List<Topping> getMeats() {
        return new ArrayList<>(meats);
    }

    public List<Topping> getCheeses() {
        return new ArrayList<>(cheeses);
    }

    public List<String> getSauces() {
        return new ArrayList<>(sauces);
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public double calculatePrice() {
        double total = size.getBasePrice();

        // add meat costs
        for (Topping meat : meats) {
            total += getMeatPrice(size) * meat.getQuantity();
        }

        // add cheese costs
        for (Topping cheese : cheeses) {
            total += getCheesePrice(size) * cheese.getQuantity();
        }

        // regular toppings and sauces are free

        return total;
    }

    private double getMeatPrice(PizzaSize size) {
        switch (size) {
            case PERSONAL_8:
                return 1.00;
            case MEDIUM_12:
                return 2.00;
            case LARGE_16:
                return 3.00;
            default: return 0;
        }
    }

    private double getCheesePrice(PizzaSize size) {
        switch (size) {
            case PERSONAL_8:
                return 0.75;
            case MEDIUM_12:
                return 1.50;
            case LARGE_16:
                return 2.25;
            default: return 0;
        }
    }



    @Override
    public String toString() {
        String result = size + " " + crustType + " Pizza\n";

        if (!meats.isEmpty()) {
            result += "  Meats: " + meats + "\n";
        }
        if (!cheeses.isEmpty()) {
            result += "  Cheeses: " + cheeses + "\n";
        }
        if (!regularToppings.isEmpty()) {
            result += "  Toppings: " + regularToppings + "\n";
        }
        if (!sauces.isEmpty()) {
            result += "  Sauces: " + sauces + "\n";
        }

        result += "  Price: $" + String.format("%.2f", calculatePrice());
        return result;
    }
}
