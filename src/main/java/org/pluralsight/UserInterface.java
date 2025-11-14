package org.pluralsight;

import org.pluralsight.Enum.CrustType;
import org.pluralsight.Enum.DrinkSize;
import org.pluralsight.Enum.PizzaSize;
import org.pluralsight.model.*;
import org.pluralsight.fileManager.Receipt;

import java.util.Scanner;

public class UserInterface {



        private Scanner scanner;
        private Order currentOrder;

        public UserInterface() {
            this.scanner = new Scanner(System.in);
            this.currentOrder = null;
        }


        public void start() {
            boolean running = true;

            while (running) {
                System.out.println("\n================================");
                System.out.println("   Welcome to PIZZA-licious!   ");
                System.out.println("================================");
                System.out.println("1) New Order");
                System.out.println("0) Exit");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    startNewOrder();
                } else if (choice == 0) {
                    running = false;
                    System.out.println("Thanks for visiting!");
                }
            }

            scanner.close();
        }

       //taking new order
        private void startNewOrder() {
            currentOrder = new Order();

            boolean ordering = true;

            while (ordering) {
                System.out.println("\n================================");
                System.out.println("        CURRENT ORDER           ");
                System.out.println("================================");

                // show what's in order
                if (currentOrder.isEmpty()) {
                    System.out.println("(Order is empty)");
                } else {
                    System.out.println(currentOrder);
                }

                System.out.println("\n1) Add Custom Pizza");
                System.out.println("2) Add Signature Pizza");
                System.out.println("3) Add Drink");
                System.out.println("4) Add Garlic Knots");
                System.out.println("5) Checkout");
                System.out.println("0) Cancel Order");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    addPizza();
                } else if (choice == 2) {
                    addSignaturePizza();
                } else if (choice == 3) {
                    addDrink();
                } else if (choice == 4) {
                    addGarlicKnots();
                } else if (choice == 5) {
                    checkout();
                    ordering = false;
                } else if (choice == 0) {
                    System.out.println("Order cancelled.");
                    currentOrder = null;
                    ordering = false;
                }
            }
        }

        // add pizza to order
        private void addPizza() {
            System.out.println("\n=== BUILD YOUR PIZZA ===");

            //pick which size
            System.out.println("\nSelect size:");
            System.out.println("1) Personal 8\" - $8.50");
            System.out.println("2) Medium 12\" - $12.00");
            System.out.println("3) Large 16\" - $16.50");
            System.out.print("Choose: ");
            int sizeChoice = scanner.nextInt();
            scanner.nextLine();

            PizzaSize size;
            if (sizeChoice == 1) {
                size = PizzaSize.PERSONAL_8;
            } else if (sizeChoice == 2) {
                size = PizzaSize.MEDIUM_12;
            } else {
                size = PizzaSize.LARGE_16;
            }

            // pick crust
            System.out.println("\nSelect crust:");
            System.out.println("1) Thin");
            System.out.println("2) Regular");
            System.out.println("3) Thick");
            System.out.println("4) Cauliflower");
            System.out.print("Choose: ");
            int crustChoice = scanner.nextInt();
            scanner.nextLine();

            CrustType crust;
            if (crustChoice == 1) {
                crust = CrustType.THIN;
            } else if (crustChoice == 2) {
                crust = CrustType.REGULAR;
            } else if (crustChoice == 3) {
                crust = CrustType.THICK;
            } else {
                crust = CrustType.CAULIFLOWER;
            }

            // start building the pizza by calling PizzaBuilder
            PizzaBuilder builder = new PizzaBuilder(size, crust);

            // add meats if needed
            System.out.println("\nAdd meats? (Y/N): ");
            String answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("Y")) {
                addMeats(builder);
            }

            // add cheese if needed
            System.out.println("Add cheese? (Y/N): ");
            answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("Y")) {
                addCheese(builder);
            }

            // add toppings if needed
            System.out.println("Add toppings? (Y/N): ");
            answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("Y")) {
                addToppings(builder);
            }

            // add sauce
            System.out.println("Add sauce? (Y/N): ");
            answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("Y")) {
                addSauces(builder);
            }

            // stuffed crust yes or no
            System.out.println("Stuffed crust? (Y/N): ");
            answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("Y")) {
                builder.withStuffedCrust(true);
            }

            // build pizza and add to order
            Pizza pizza = builder.build();
            currentOrder.addPizza(pizza);
            System.out.println("\n Pizza added! Price: $" + String.format("%.2f", pizza.calculatePrice()));
        }

        // add meats option to pizza
        private void addMeats(PizzaBuilder builder) {
            boolean adding = true;

            while (adding) {
                System.out.println("\nMeats:");
                System.out.println("1) Pepperoni");
                System.out.println("2) Sausage");
                System.out.println("3) Ham");
                System.out.println("4) Bacon");
                System.out.println("5) Chicken");
                System.out.println("6) Meatball");
                System.out.println("0) Done");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    adding = false;
                } else {
                    String meat = "";
                    if (choice == 1) meat = "pepperoni";
                    else if (choice == 2) meat = "sausage";
                    else if (choice == 3) meat = "ham";
                    else if (choice == 4) meat = "bacon";
                    else if (choice == 5) meat = "chicken";
                    else if (choice == 6) meat = "meatball";

                    if (!meat.isEmpty()) {
                        System.out.print("Quantity (1=regular, 2=double): ");
                        int qty = scanner.nextInt();
                        scanner.nextLine();

                        builder.addMeat(meat, qty);
                        System.out.println("Added " + meat + " x" + qty);
                    }
                }
            }
        }

        // add cheese types to pizza
        private void addCheese(PizzaBuilder builder) {
            boolean adding = true;

            while (adding) {
                System.out.println("\nCheeses:");
                System.out.println("1) Mozzarella");
                System.out.println("2) Parmesan");
                System.out.println("3) Ricotta");
                System.out.println("4) Goat Cheese");
                System.out.println("5) Buffalo");
                System.out.println("0) Done");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    adding = false;
                } else {
                    String cheese = "";
                    if (choice == 1) cheese = "mozzarella";
                    else if (choice == 2) cheese = "parmesan";
                    else if (choice == 3) cheese = "ricotta";
                    else if (choice == 4) cheese = "goat cheese";
                    else if (choice == 5) cheese = "buffalo";

                    if (!cheese.isEmpty()) {
                        System.out.print("Quantity (1=regular, 2=extra): ");
                        int qty = scanner.nextInt();
                        scanner.nextLine();

                        builder.addCheese(cheese, qty);
                        System.out.println("Added " + cheese + " x" + qty);
                    }
                }
            }
        }

        // add toppings to pizza
        private void addToppings(PizzaBuilder builder) {
            boolean adding = true;

            while (adding) {
                System.out.println("\nToppings (FREE):");
                System.out.println("1) Mushrooms");
                System.out.println("2) Onions");
                System.out.println("3) Bell Peppers");
                System.out.println("4) Olives");
                System.out.println("5) Tomatoes");
                System.out.println("6) Spinach");
                System.out.println("7) Basil");
                System.out.println("8) Pineapple");
                System.out.println("9) Anchovies");
                System.out.println("0) Done");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    adding = false;
                } else {
                    String topping = "";
                    if (choice == 1) topping = "mushrooms";
                    else if (choice == 2) topping = "onions";
                    else if (choice == 3) topping = "bell peppers";
                    else if (choice == 4) topping = "olives";
                    else if (choice == 5) topping = "tomatoes";
                    else if (choice == 6) topping = "spinach";
                    else if (choice == 7) topping = "basil";
                    else if (choice == 8) topping = "pineapple";
                    else if (choice == 9) topping = "anchovies";

                    if (!topping.isEmpty()) {
                        builder.addRegularTopping(topping);
                        System.out.println("Added " + topping);
                    }
                }
            }
        }

        // add sauces to pizza
        private void addSauces(PizzaBuilder builder) {
            boolean adding = true;

            while (adding) {
                System.out.println("\nSauces (FREE):");
                System.out.println("1) Marinara");
                System.out.println("2) Alfredo");
                System.out.println("3) Pesto");
                System.out.println("4) BBQ");
                System.out.println("5) Buffalo");
                System.out.println("6) Olive Oil");
                System.out.println("0) Done");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    adding = false;
                } else {
                    String sauce = "";
                    if (choice == 1) sauce = "marinara";
                    else if (choice == 2) sauce = "alfredo";
                    else if (choice == 3) sauce = "pesto";
                    else if (choice == 4) sauce = "bbq";
                    else if (choice == 5) sauce = "buffalo";
                    else if (choice == 6) sauce = "olive oil";

                    if (!sauce.isEmpty()) {
                        builder.addSauce(sauce);
                        System.out.println("Added " + sauce + " sauce");
                    }
                }
            }
        }

        // add drink to order
        private void addDrink() {
            System.out.println("\n=== ADD DRINK ===");
            System.out.println("1) Small - $2.00");
            System.out.println("2) Medium - $2.50");
            System.out.println("3) Large - $3.00");
            System.out.print("Choose size: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            DrinkSize size;
            if (choice == 1) {
                size = DrinkSize.SMALL;
            } else if (choice == 2) {
                size = DrinkSize.MEDIUM;
            } else {
                size = DrinkSize.LARGE;
            }

            System.out.print("Flavor (Coke, Sprite, etc.): ");
            String flavor = scanner.nextLine();

            Drink drink = new Drink(size, flavor);
            currentOrder.addDrink(drink);
            System.out.println("Drink added! Price: $" + String.format("%.2f", drink.getPrice()));
        }

        // add garlic knots to order
        private void addGarlicKnots() {
            System.out.print("\nHow many orders of garlic knots? ");
            int qty = scanner.nextInt();
            scanner.nextLine();

            currentOrder.addGarlicKnots(qty);
            System.out.println("Added " + qty + " orders of garlic knots ($1.50 each)");
        }

        // checkout and must not be completely empty
        private void checkout() {

            if (!currentOrder.isValid()) {
                System.out.println("\n Error: Order is invalid!");
                System.out.println("If no pizzas, you must have drinks or garlic knots.");
                return;
            }

            // show order summary here
            System.out.println("\n" + currentOrder);

            System.out.println("\n1) Confirm Order");
            System.out.println("0) Cancel");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {

                Receipt.saveOrder(currentOrder);

                System.out.println("\n Order confirmed!");
                System.out.println("Total: $" + String.format("%.2f", currentOrder.calculateTotal()));
                System.out.println("Thank you for your order!");

                currentOrder = null;
            } else {
                System.out.println("Order cancelled.");
                currentOrder = null;
            }
        }
//bonus signature pizzaa
    private void addSignaturePizza() {
        System.out.println("\n=== SIGNATURE PIZZAS ===");
        System.out.println("1) Margherita (12\" - Mozzarella, Tomatoes, Basil, Marinara, Olive Oil)");
        System.out.println("2) Veggie (8\" - Bell Peppers, Spinach, Olives, Onions, Marinara, Mozzarella)");
        System.out.println("0) Back");
        System.out.print("Choose: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            // create margherita pizza #1
            System.out.println("\n1) Order as-is");
            System.out.println("2) Customize toppings");
            System.out.print("Choose: ");

            int customize = scanner.nextInt();
            scanner.nextLine();

            if (customize == 1) {
               // default margherita pizza as it is
                MargheritaPizza pizza = MargheritaPizza.createDefault();
                currentOrder.addPizza(pizza);
                System.out.println("Margherita pizza added! Price: $" + String.format("%.2f", pizza.calculatePrice()));
            } else {
                // with extra topping...
                customizeMargherita();
            }

        } else if (choice == 2) {
            // create veggie pizza #2
            System.out.println("\n1) Order as-is");
            System.out.println("2) Customize toppings");
            System.out.print("Choose: ");

            int customize = scanner.nextInt();
            scanner.nextLine();
       // default veggie pizza as it is
            if (customize == 1) {
                // Default Veggie
                VeggiePizza pizza = VeggiePizza.createDefault();
                currentOrder.addPizza(pizza);
                System.out.println("Veggie pizza added! Price: $" + String.format("%.2f", pizza.calculatePrice()));
            } else {
                // customize veggie with extra topping...
                customizeVeggie();
            }
        }
    }

    private void customizeVeggie() {
        PizzaBuilder builder = new PizzaBuilder(PizzaSize.PERSONAL_8, CrustType.REGULAR)
                .addCheese("mozzarella", 1)
                .addRegularTopping("bell peppers")
                .addRegularTopping("spinach")
                .addRegularTopping("olives")
                .addRegularTopping("onions")
                .addSauce("marinara");

        customizeSignaturePizza(builder, "Veggie",
                "Mozzarella, Bell Peppers, Spinach, Olives, Onions, Marinara");
    }

    private void customizeMargherita() {
        PizzaBuilder builder = new PizzaBuilder(PizzaSize.MEDIUM_12, CrustType.REGULAR)
                .addCheese("mozzarella", 1)
                .addRegularTopping("tomatoes")
                .addRegularTopping("basil")
                .addSauce("marinara")
                .addSauce("olive oil");

        customizeSignaturePizza(builder, "Margherita",
                "Mozzarella, Tomatoes, Basil, Marinara, Olive Oil");
    }


    //helper method for custom veggie and margherita
    private void customizeSignaturePizza(PizzaBuilder builder, String pizzaName, String startingToppings) {
        System.out.println("\nStarting with: " + startingToppings);

        offerCustomizations(builder);

        Pizza pizza = builder.build();
        currentOrder.addPizza(pizza);
        System.out.println("Custom " + pizzaName + " added! Price: $" +
                String.format("%.2f", pizza.calculatePrice()));
    }

    private void offerCustomizations(PizzaBuilder builder) {
        if (askYesNo("\nAdd meats?")) {
            addMeats(builder);
        }

        if (askYesNo("Add more cheese?")) {
            addCheese(builder);
        }

        if (askYesNo("Add more toppings?")) {
            addToppings(builder);
        }
    }

    private boolean askYesNo(String question) {
        System.out.println(question + " (Y/N): ");
        String answer = scanner.nextLine();
        return answer.equalsIgnoreCase("Y");
    }
    }

