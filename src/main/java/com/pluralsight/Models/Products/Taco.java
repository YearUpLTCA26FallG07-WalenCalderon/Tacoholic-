package com.pluralsight.Models.Products;

import com.pluralsight.Enums.Sauce;
import com.pluralsight.Enums.Taco.*;
import com.pluralsight.Models.Products.Toppings.Topping;

import java.util.List;

public class Taco extends Product {
    private TacoSize size;
    private Shell shell;
    private List<Topping> toppings;
    private List<Sauce> sauces;
    private List<Side> sides;
    private boolean covered;
    private double price;


    public Taco(TacoSize size, Shell shell, List<Topping> toppings, List<Sauce> sauces, List<Side> sides, boolean covered) {
        super();
        this.size = size;
        this.shell = shell;
        this.toppings = toppings;
        this.sauces = sauces;
        this.sides = sides;
        this.covered = covered;
    }




    @Override
    public double getPrice() {
        double total = size.getBasePrice();

        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }

        return total;
    }



    //getters and setters
    public TacoSize getSize() {
        return size;
    }

    public void setSize(TacoSize size) {
        this.size = size;
    }
    public Shell getShell() {
        return shell;
    }

    public void setShell(Shell shell) {
        this.shell = shell;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public List<Sauce> getSauces() {
        return sauces;
    }

    public void setSauces(List<Sauce> sauces) {
        this.sauces = sauces;
    }

    public List<Side> getSides() {
        return sides;
    }

    public void setSides(List<Side> sides) {
        this.sides = sides;
    }

    public boolean isCovered() {
        return covered;
    }

    public void setCovered(boolean covered) {
        this.covered = covered;
    }




    public String getDetails() {
        String details = toString();

        return details;
    }


    //to String
    @Override
    public String toString() {
        return "Size: " + size
                + "\nShell: " + shell
                + "\nToppings: " + toppings
                + "\nSauces: " + sauces
                + "\nSides: " + sides
                + "\nCovered with salsa and queso: " + (covered ? "Yes" : "No");
    }

}
