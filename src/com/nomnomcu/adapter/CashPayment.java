package com.nomnomcu.adapter;

public class CashPayment implements Payment {
    @Override
    public double calculateTotalPrice(double basePrice) {
        return basePrice;
    }

    @Override
    public String generatePaymentDetails() {
        return "Cash Payment";
    }
}