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



    //this should be formatted to the user
    @Override
    public String getDetails() {
        StringBuilder details = new StringBuilder();

        String sizeLabel = size == TacoSize.THREE_TACO_PLATE
                ? "3-Taco Plate"
                : size.name();

        details.append(String.format("Taco - %s ($%.2f)%n", sizeLabel, getPrice()));
        details.append("  Shell: ").append(shell.name().replace('_', ' ')).append('\n');

        details.append("  Toppings:").append(toppings.isEmpty() ? " None\n" : "\n");
        for (Topping topping : toppings) {
            details.append("    - ").append(topping).append('\n');
        }

        details.append("  Sauces:").append(sauces.isEmpty() ? " None\n" : "\n");
        for (Sauce sauce : sauces) {
            details.append("    - ").append(sauce.name().replace('_', ' ')).append('\n');
        }

        details.append("  Sides:").append(sides.isEmpty() ? " None\n" : "\n");
        for (Side side : sides) {
            details.append("    - ").append(side).append('\n');
        }

        details.append("  Covered with salsa and queso: ").append(covered ? "Yes" : "No");
        return details.toString();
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
