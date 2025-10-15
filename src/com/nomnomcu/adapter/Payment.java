package com.nomnomcu.adapter;

public interface Payment {
    double calculateTotalPrice(double basePrice);
    String generatePaymentDetails();
}