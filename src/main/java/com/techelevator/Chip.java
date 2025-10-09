package com.techelevator;

public class Chip extends Product{
    public Chip(String name, double price, String accessCode) {
        super(name, price,accessCode);
    }

    @Override
    public void dispenseMessage() {
        System.out.println("Crunch Crunch, Yum!");
    }
}
