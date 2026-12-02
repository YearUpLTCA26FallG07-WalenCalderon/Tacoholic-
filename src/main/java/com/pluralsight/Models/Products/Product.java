package com.pluralsight.Models.Products;

import com.pluralsight.Enums.Taco.TacoSize;

public abstract class Product {
    private String name;

    public Product() {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPrice();

    public abstract String getDetails();

}
