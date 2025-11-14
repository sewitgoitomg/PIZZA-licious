package org.pluralsight.model;

import org.junit.jupiter.api.Test;
import org.pluralsight.Enum.CrustType;
import org.pluralsight.Enum.DrinkSize;
import org.pluralsight.Enum.PizzaSize;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    @Test
    public void testEmptyOrderIsInvalid() {
        // test the logic rule: empty orders can't be checkout
        Order order = new Order();

        assertFalse(order.isValid(), "Empty order should be invalid");
    }


    @Test
    public void testOrderWithOnlyDrinkIsValid() {
        // test if user can check out with drink only
        Order order = new Order();
        Drink drink = new Drink(DrinkSize.MEDIUM, "Coke");

        order.addDrink(drink);

        assertTrue(order.isValid(), "order with only drink should be valid");
    }

    // price calculation
    @Test
    public void testCalculateTotalWithMultipleItems() {
        Order order = new Order();

        // pizza: $8.50 for base + $1.00 for pepperoni = $9.50
        Pizza pizza = new PizzaBuilder(PizzaSize.PERSONAL_8, CrustType.THIN)
                .addMeat("pepperoni", 1)
                .build();

        // drink total should be 2$
        Drink drink = new Drink(DrinkSize.SMALL, "Sprite");

        // garlic Knots: $3(2 × $1.50)
        order.addPizza(pizza);
        order.addDrink(drink);
        order.addGarlicKnots(2);

        // Total: $9.50 + $2.00 + $3.00 = $14.50
        assertEquals(14.50, order.calculateTotal(), 0.01, "Total should be $14.50");
    }

    // testing total is 5 (2+3), not just 3
    @Test
    public void testAddGarlicKnotsTotal() {
        Order order = new Order();

        order.addGarlicKnots(2);
        order.addGarlicKnots(3);

        assertEquals(5, order.getGarlicKnots().getQuantity(),
                "Garlic knots should accumulate to 5");
    }


    @Test
    public void testAddNullPizzaThrowsException() {
        Order order = new Order();

        assertThrows(IllegalArgumentException.class, () -> {
            order.addPizza(null);
        }, "Adding null pizza should throw exception");
    }

}