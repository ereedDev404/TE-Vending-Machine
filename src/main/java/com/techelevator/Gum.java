package com.techelevator;

public class Gum extends Product{
    public Gum(String name, double price, String accessCode) {
        super(name, price,accessCode);
    }

    @Override
    public void dispenseMessage() {
        System.out.println("Chew Chew, Yum!");
    }
}
