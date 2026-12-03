package com.pluralsight.Models.Products;

import com.pluralsight.Enums.SideType;

// Represents a side selected for a taco.
public class Side extends Product{
    private final SideType type;

    public Side(SideType type) {
        this.type = type;
    }

    //To String method
    @Override
    public String toString() {
        return getDetails();
    }

    @Override
    public double getPrice() {
        return 0; //is 0 sides are already included
    }
    // Display the side name with spaces in the summary.
    @Override
    public String getDetails() {
        return type.name().replace('_', ' ');
    }

}
