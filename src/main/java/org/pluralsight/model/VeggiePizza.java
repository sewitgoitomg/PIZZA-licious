package org.pluralsight.model;

import org.pluralsight.Enum.CrustType;
import org.pluralsight.Enum.PizzaSize;

public class VeggiePizza extends SignaturePizza {

    private VeggiePizza(PizzaBuilder builder) {
        super(builder, "Veggie");
    }


    public static VeggiePizza createDefault() {
        PizzaBuilder builder = new PizzaBuilder(PizzaSize.PERSONAL_8, CrustType.REGULAR)
                .addCheese("mozzarella", 1)
                .addRegularTopping("bell peppers")
                .addRegularTopping("spinach")
                .addRegularTopping("olives")
                .addRegularTopping("onions")
                .addSauce("marinara");

        return new VeggiePizza(builder);
    }


    public static VeggiePizza createCustom(PizzaBuilder builder) {
        return new VeggiePizza(builder);
    }
}
