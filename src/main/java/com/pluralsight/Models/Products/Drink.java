package com.pluralsight.Models.Products;

import com.pluralsight.Enums.DrinkSize;

public class Drink extends Product {
    private DrinkSize drinkSize;
    private String drinkFlavor;

    public Drink(DrinkSize drinkSize, String drinkFlavor) {
        this.drinkSize = drinkSize;
        this.drinkFlavor = drinkFlavor;
    }


    @Override
    public double getPrice(){
    return drinkSize.getPrice();
    }

    @Override
    public String getDetails(){

        return String.format("Drink: %s %s ($%.2f)", drinkSize, drinkFlavor, getPrice());
    }

    @Override
    public String toString(){
        return getDetails();
    }


}
