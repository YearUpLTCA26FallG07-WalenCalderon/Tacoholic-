package com.pluralsight.Models.Products.Toppings;

import com.pluralsight.Enums.Taco.TacoSize;
import com.pluralsight.Enums.Taco.Topping.CheeseType;

public class Cheese extends Topping implements Premiun {
    private final CheeseType type;

    public Cheese(int quantity, CheeseType type) {
        super(quantity);
        this.type = type;
    }

    @Override
    public String getName() {
        return type.name();
    }

    @Override
    public double getPrice(TacoSize size) {
        double price = switch (size) {
            case SINGLE -> 0.75;
            case THREE_TACO_PLATE -> 1.50;
            case BURRITO -> 2.25;
        };

        if (getQuantity() == 2) {
            price += getExtraPrice(size);
        }

        return price;
    }

    @Override
    public double getExtraPrice(TacoSize size) {
        return switch (size) {
            case SINGLE -> 0.30;
            case THREE_TACO_PLATE -> 0.60;
            case BURRITO -> 0.90;
        };
    }
}
