package com.nomnomcu.model;

public abstract class Confectionery {
    
    protected String name;
    protected String softness;
    protected String topping;
    protected double basePrice;
    protected String paymentType;
    protected String paymentDetails;
    protected double finalPrice;

    public Confectionery(String name, String softness, String topping, double basePrice, String paymentType) {
        this.name = name;
        this.softness = softness;
        this.topping = (topping == null || topping.isEmpty()) ? "--" : topping;
        this.basePrice = basePrice;
        this.paymentType = paymentType;
    }

    public abstract String getType();

    // Getters
    public String getName() { return name; }
    public String getSoftness() { return softness; }
    public String getTopping() { return topping; }
    public String getPaymentType() { return paymentType; }
    public double getFinalPrice() { return finalPrice; }
    public String getPaymentDetails() { return paymentDetails; }
    public double getBasePrice() { return basePrice; }

    // Setters
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }
    public void setPaymentDetails(String paymentDetails) { this.paymentDetails = paymentDetails; }
}