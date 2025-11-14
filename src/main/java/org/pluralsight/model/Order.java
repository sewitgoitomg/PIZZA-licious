package org.pluralsight.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


public class Order {

    private String orderId;  // Simple string ID
    private LocalDateTime timestamp;
    private List<Pizza> pizzas;
    private List<Drink> drinks;
    private GarlicKnots garlicKnots;  // Can be null if none ordered

    // Constructor
    public Order() {
        this.timestamp = LocalDateTime.now();
        this.orderId = generateOrderId();  // this created ID from timestamp
        this.pizzas = new ArrayList<>();
        this.drinks = new ArrayList<>();
        this.garlicKnots = null;
    }

    // this generates order ID from timestamp
    private String generateOrderId() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return timestamp.format(formatter);
    }


    public String getOrderId() {
        return orderId;
    }



    public void addPizza(Pizza pizza) {
        if (pizza == null) {
            throw new IllegalArgumentException("Pizza cannot be null!");
        }
        pizzas.add(pizza);
    }

    public void addDrink(Drink drink) {
        if (drink == null) {
            throw new IllegalArgumentException("Drink cannot be null!");
        }
        drinks.add(drink);
    }

    public void addGarlicKnots(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1!");
        }

        if (garlicKnots == null) {
            garlicKnots = new GarlicKnots(quantity);
        } else {

            garlicKnots.setQuantity(garlicKnots.getQuantity() + quantity);
        }
    }



    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<Pizza> getPizzas() {
        return new ArrayList<>(pizzas);
    }

    public List<Drink> getDrinks() {
        return new ArrayList<>(drinks);
    }

    public GarlicKnots getGarlicKnots() {
        return garlicKnots;
    }


    public boolean isEmpty() {
        return pizzas.isEmpty() && drinks.isEmpty() && garlicKnots == null;
    }


    public boolean isValid() {
        // order can't be completely empty
        if (isEmpty()) {
            return false;
        }


        if (pizzas.isEmpty()) {
            return !drinks.isEmpty() || garlicKnots != null;
        }

        return true;
    }



    public double calculateTotal() {
        double total = 0.0;


        for (Pizza pizza : pizzas) {
            total += pizza.calculatePrice();
        }


        for (Drink drink : drinks) {
            total += drink.getPrice();
        }


        if (garlicKnots != null) {
            total += garlicKnots.getTotalPrice();
        }

        return total;
    }



    @Override
    public String toString() {
        String result = "ORDER #" + orderId + "\n";

        for (Pizza p : pizzas) {
            result += p + "\n";
        }
        for (Drink d : drinks) {
            result += d + "\n";
        }
        if (garlicKnots != null) {
            result += garlicKnots + "\n";
        }

        result += "TOTAL: $" + calculateTotal();
        return result;
    }
}