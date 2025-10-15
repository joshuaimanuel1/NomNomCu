package com.nomnomcu.adapter;

import java.util.Random;

public class TransferPaymentAdapter implements Payment {
    @Override
    public double calculateTotalPrice(double basePrice) {
        return basePrice * 1.10;
    }

    @Override
    public String generatePaymentDetails() {
        Random rand = new Random();
        long accountNumber = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(accountNumber);
    }
}