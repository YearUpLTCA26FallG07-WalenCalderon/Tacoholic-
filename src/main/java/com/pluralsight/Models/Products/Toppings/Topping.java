package com.pluralsight.Models.Products.Toppings;

import com.pluralsight.Enums.Taco.TacoSize;

import com.pluralsight.Models.Products.Product;

public abstract class Topping {

private int quantity;

    public Topping(int quantity) {
        this.quantity = quantity;
    }




    //getter and setter
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public abstract String getName();


    public abstract double getPrice(TacoSize size);

    // Displays the topping name and marks a double portion as extra.
    @Override
    public String toString() {
        String name = getName().replace('_', ' ');
        return quantity == 2 ? name + " (extra)" : name;
    }
}
