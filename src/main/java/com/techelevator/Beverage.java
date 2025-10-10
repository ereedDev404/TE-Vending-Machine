package com.techelevator;

public class Beverage extends Product {

    public Beverage(String name, double price, String accessCode, String type) {
        super(name, price,accessCode, type);
    }

    @Override
    public void dispenseMessage() {
        System.out.println("Glug Glug, Yum!");
    }
}
