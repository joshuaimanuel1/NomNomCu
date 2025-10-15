package com.nomnomcu.model;

public class Cupcake extends Confectionery {
    public Cupcake(String name, String softness, String topping, double basePrice, String paymentType) {
        super(name, softness, topping, basePrice, paymentType);
    }

    @Override
    public String getType() {
        return "Cupcake";
    }
}