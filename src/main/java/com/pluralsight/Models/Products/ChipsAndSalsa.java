package com.pluralsight.Models.Products;

import com.pluralsight.Enums.Sauce;

public class ChipsAndSalsa extends Product{
    private Sauce sauce;
    private double price = 1.50;

    public ChipsAndSalsa(Sauce sauce) {
        this.sauce = sauce;
    }


    @Override
    public double getPrice() {
        return this.price;
    }

    @Override
    public String getDetails() {
        //return "Your Chips and Salsa is" + sauce +" and the price is $" + this.price;
        return String.format("Chips & salsa with %s (%.2f)",  sauce.name().replace('_', ' '), getPrice()); //fixing isSALSA_VERDE on console app by formatting
    }


    @Override
    public String toString(){
        return getDetails();
    }
}
