package com.pluralsight.Models.Products.Toppings;

import com.pluralsight.Enums.Taco.TacoSize;
import com.pluralsight.Enums.Taco.Topping.MeatType;

public class Meat extends Topping implements Premiun {
    private final MeatType type;

    public Meat(int quantity, MeatType type) {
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
            case SINGLE -> 1.00;
            case THREE_TACO_PLATE -> 2.00;
            case BURRITO -> 3.00;
        };

        if (getQuantity() == 2) {
            price += getExtraPrice(size);
        }

        return price;
    }

    @Override
    public double getExtraPrice(TacoSize size) {
        return switch (size) {
            case SINGLE -> 0.50;
            case THREE_TACO_PLATE -> 1.00;
            case BURRITO -> 1.50;
        };
    }


}
