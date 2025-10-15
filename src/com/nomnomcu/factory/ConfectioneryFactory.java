package com.nomnomcu.factory;

import com.nomnomcu.model.Confectionery;
import com.nomnomcu.model.Cupcake;
import com.nomnomcu.model.Tart;

public class ConfectioneryFactory {
    public static Confectionery createConfectionery(String type, String name, String softness, String topping, double price, String paymentType) {
        if (type.equalsIgnoreCase("Cupcake")) {
            return new Cupcake(name, softness, topping, price, paymentType);
        } else if (type.equalsIgnoreCase("Tart")) {
            return new Tart(name, softness, topping, price, paymentType);
        }
        return null;
    }
}