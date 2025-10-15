package com.nomnomcu.adapter;

import java.util.Random;

public class CryptoPaymentAdapter implements Payment {
    @Override
    public double calculateTotalPrice(double basePrice) {
        return basePrice * 1.50;
    }

    @Override
    public String generatePaymentDetails() {
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder address = new StringBuilder("0x");
        Random rand = new Random();
        for (int i = 0; i < 12; i++) {
            address.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return address.toString();
    }
}