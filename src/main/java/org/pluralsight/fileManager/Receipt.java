package org.pluralsight.fileManager;

import org.pluralsight.model.Drink;
import org.pluralsight.model.GarlicKnots;
import org.pluralsight.model.Order;
import org.pluralsight.model.Pizza;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private static final String FILE_PATH = "src/main/resources/receipts.csv";

    public static void saveOrder(Order order) {
        try {
            FileWriter fw = new FileWriter(FILE_PATH, true);
            BufferedWriter writer = new BufferedWriter(fw);


            String date = order.getTimestamp()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));


            writer.write("=".repeat(50));
            writer.newLine();
            writer.write("Order: " + order.getOrderId());
            writer.newLine();
            writer.write("Date: " + date);
            writer.newLine();
            writer.write("=".repeat(50));
            writer.newLine();


            for (Pizza pizza : order.getPizzas()) {
                writer.write("  - Pizza: " + pizza.getSize() + " " + pizza.getCrustType());

                if (!pizza.getMeats().isEmpty()) {
                    writer.write(", " + pizza.getMeats());
                }
                if (!pizza.getCheeses().isEmpty()) {
                    writer.write(", " + pizza.getCheeses());
                }
                if (!pizza.getRegularToppings().isEmpty()) {
                    writer.write(", " + pizza.getRegularToppings());
                }
                if (!pizza.getSauces().isEmpty()) {
                    writer.write(", " + pizza.getSauces());
                }
                if (pizza.isStuffedCrust()) {
                    writer.write(", Stuffed Crust");
                }

                writer.write(", $" + String.format("%.2f", pizza.calculatePrice()));
                writer.newLine();
            }

            for (Drink drink : order.getDrinks()) {
                writer.write("  - Drink: " + drink.getSize() + " " + drink.getFlavor() +
                        ", $" + String.format("%.2f", drink.getPrice()));
                writer.newLine();
            }


            if (order.getGarlicKnots() != null) {
                GarlicKnots knots = order.getGarlicKnots();
                writer.write("  - Garlic Knots: x" + knots.getQuantity() +
                        ", $" + String.format("%.2f", knots.getTotalPrice()));
                writer.newLine();
            }


            writer.write("-".repeat(50));
            writer.newLine();
            writer.write("  Total: $" + String.format("%.2f", order.calculateTotal()));
            writer.newLine();
            writer.write("=".repeat(50));
            writer.newLine();
            writer.newLine();

            writer.close();
            fw.close();

            System.out.println("Receipt saved to " + FILE_PATH);

        } catch (IOException e) {
            System.out.println("Failed to save receipt: " + e.getMessage());
        }
    }
}