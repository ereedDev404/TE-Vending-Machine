package com.techelevator;

public class Gum extends Product{
    public Gum(String name, double price, String accessCode, String type) {
        super(name, price,accessCode, type);
    }

    @Override
    public void dispenseMessage() {
        System.out.println("Chew Chew, Yum!");
    }
}
