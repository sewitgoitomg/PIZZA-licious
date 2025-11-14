package org.pluralsight.model;

import org.pluralsight.Enum.DrinkSize;

public class Drink {
    private DrinkSize size;
    private String flavor;


    public Drink(DrinkSize size, String flavor) {
            if (size == null) {
                throw new IllegalArgumentException("Drink size is required!");
            }
            if (flavor == null || flavor.trim().isEmpty()) {
                throw new IllegalArgumentException("Drink flavor is required!");
            }

            this.size = size;
            this.flavor = flavor.trim();
        }


        public DrinkSize getSize () {
            return size;
        }

        public String getFlavor () {
            return flavor;
        }


        public double getPrice () {
            return size.getPrice();
        }

        @Override
        public String toString () {
            return size + " " + flavor + " - $" + String.format("%.2f", getPrice());


        }

    }
