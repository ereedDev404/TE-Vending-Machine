package com.techelevator;

public class Product {
    private String name;
    private double price;
    private int quantity;
    private String accessCode;

    public Product(String name, double price, String accessCode) {
        this.name = name;
        this.price = price;
        this.accessCode = accessCode;
        quantity = 5;
    }

    public String getAccessCode() {
        return accessCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Method to override
    public void dispenseMessage() {
        System.out.println("Enjoy");
    }
}
