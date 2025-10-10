package com.techelevator;

public class Chip extends Product{
    public Chip(String name, double price, String accessCode, String type) {
        super(name, price,accessCode, type);
    }

    @Override
    public void dispenseMessage() {
        System.out.println("Crunch Crunch, Yum!");
    }
}
