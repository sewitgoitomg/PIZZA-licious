package org.pluralsight.model;

import org.pluralsight.Enum.CrustType;
import org.pluralsight.Enum.PizzaSize;

public class MargheritaPizza extends SignaturePizza {

    private MargheritaPizza(PizzaBuilder builder) {
        super(builder, "Margherita");
    }


    public static MargheritaPizza createDefault() {
        PizzaBuilder builder = new PizzaBuilder(PizzaSize.MEDIUM_12, CrustType.REGULAR)
                .addCheese("mozzarella", 1)
                .addRegularTopping("tomatoes")
                .addRegularTopping("basil")
                .addSauce("marinara")
                .addSauce("olive oil");

        return new MargheritaPizza(builder);
    }


    public static MargheritaPizza createCustom(PizzaBuilder builder) {
        return new MargheritaPizza(builder);
    }
}
