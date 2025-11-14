package org.pluralsight.model;

import org.pluralsight.Enum.CrustType;
import org.pluralsight.Enum.PizzaSize;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PizzaBuilder {
    private  PizzaSize size;
    private  CrustType crustType;

    private  List<Topping> meats = new ArrayList<>();
    private  List<Topping> cheeses = new ArrayList<>();
    private  List<String> regularToppings = new ArrayList<>();
    private  List<String> sauces = new ArrayList<>();
    private boolean stuffedCrust = false;

    public PizzaBuilder(PizzaSize size, CrustType crustType) {
        if (size == null || crustType == null) throw new IllegalArgumentException("Size and crust are required");
        this.size = size;
        this.crustType = crustType;

    }

    public PizzaBuilder addMeat(String meatName, int qty) {
        if (meatName== null || meatName.trim().isEmpty()) {
            throw new IllegalArgumentException("meats is required");
        }
        if (qty < 1) throw new IllegalArgumentException("qty is required must be at least 1");

       String  name = meatName.toLowerCase().trim();

        Optional<Topping> existing = meats.stream()
                .filter(t-> t.getName().equals(name))
                .findFirst(); // Returns Optional<T> of first item

        if (existing.isPresent()) {
        //updates existing qty
            existing.get().setQuantity(qty);

        }else  {
            meats.add(new Topping(name,qty));
        }
        return this;
    }

    public PizzaBuilder addCheese(String cheeseName, int qty) {
        if (cheeseName == null || cheeseName.trim().isEmpty()) {
            throw new IllegalArgumentException("cheeses is required");
        }
        if (qty < 1) {
            throw new IllegalArgumentException("qty is required must be at least 1");
        }
        String name = cheeseName.toLowerCase().trim();

        Optional<Topping> existing = cheeses.stream()
                .filter(t -> t.getName().equals(name))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(qty);
        } else {
            cheeses.add(new Topping(name, qty));
        }

        return this;
    }
    public PizzaBuilder addSauce(String sauceName) {
        if (sauceName == null || sauceName.trim().isEmpty()) {
            throw new IllegalArgumentException("sauces is required");
        }
        String  name = sauceName.toLowerCase().trim();
        boolean alreadyExists= sauces.stream()
                .anyMatch(s->s.equals(name));
        if (!alreadyExists) {
            sauces.add(name);
        }
     return this;
    }

    public PizzaBuilder addRegularTopping(String regularToppingName) {
        if (regularToppingName == null || regularToppingName.trim().isEmpty()) {
            throw new IllegalArgumentException("regularToppings is required");
        }
        String  name = regularToppingName.toLowerCase().trim();
        boolean alreadyExists= regularToppings.stream()
                .anyMatch(t->t.equals(name));
        if (!alreadyExists) {
            regularToppings.add(name);
        }
        return this;

    }
    public PizzaBuilder withStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
        return this;}


    public PizzaSize getSize() {
        return size;
    }

    public CrustType getCrustType() {
        return crustType;
    }

    public List<Topping> getMeats() {
        return meats;
    }

    public List<Topping> getCheeses() {
        return cheeses;
    }

    public List<String> getRegularToppings() {
        return regularToppings;
    }

    public List<String> getSauces() {
        return sauces;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public Pizza build() {
        return new Pizza(this);
    }
}
