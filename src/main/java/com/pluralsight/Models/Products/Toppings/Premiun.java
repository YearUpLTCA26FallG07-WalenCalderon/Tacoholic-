package com.pluralsight.Models.Products.Toppings;

import com.pluralsight.Enums.Taco.TacoSize;

public interface Premiun {
    double getExtraPrice(TacoSize size);
}
