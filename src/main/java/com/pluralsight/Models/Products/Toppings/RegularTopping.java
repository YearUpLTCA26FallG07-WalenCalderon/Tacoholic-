package com.pluralsight.Models.Products.Toppings;

import com.pluralsight.Enums.Taco.TacoSize;
import com.pluralsight.Enums.Taco.Topping.RegularToppingType;

public class RegularTopping extends Topping {
    private String name;

    public RegularTopping(int quantity, String name) {
        super(quantity);
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice(TacoSize size) {
        return 0;
    }
}



