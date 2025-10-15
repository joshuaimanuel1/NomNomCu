package com.nomnomcu.model;

public class Tart extends Confectionery {
    public Tart(String name, String softness, String topping, double basePrice, String paymentType) {
        super(name, softness, topping, basePrice, paymentType);
    }

    @Override
    public String getType() {
        return "Tart";
    }
}