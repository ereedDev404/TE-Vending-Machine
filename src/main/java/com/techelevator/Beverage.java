package com.techelevator;

public class Beverage extends Product {

    public Beverage(String name, double price, String accessCode) {
        super(name, price,accessCode);
    }

    @Override
    public void dispenseMessage() {
        System.out.println("Glug Glug, Yum!");
    }
}
