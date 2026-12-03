package com.pluralsight.Models.Products;

import com.pluralsight.Enums.Drink.DrinkFlavor;
import com.pluralsight.Enums.Drink.DrinkSize;

public class Drink extends Product {
    private DrinkSize drinkSize;
    private DrinkFlavor drinkFlavor;

    public Drink(DrinkSize drinkSize, DrinkFlavor drinkFlavor) {
        this.drinkSize = drinkSize;
        this.drinkFlavor = drinkFlavor;
    }


    @Override
    public double getPrice(){
    return drinkSize.getPrice();
    }

    @Override
    public String getDetails(){
        return "Drink: " + drinkSize + " " + drinkFlavor;
    }

    @Override
    public String toString(){
        return getDetails();
    }


}
