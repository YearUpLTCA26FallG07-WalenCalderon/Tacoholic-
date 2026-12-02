package com.pluralsight.Enums.Taco;

public enum TacoSize {
    SINGLE(3.50),
    THREE_TACO_PLATE(5.00),
    BURRITO(8.50);

    private final double basePrice;

    TacoSize(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getBasePrice() {
        return basePrice;
    }
}
