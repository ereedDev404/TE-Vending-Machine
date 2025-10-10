package com.techelevator;

public class Candy extends Product{
    public Candy(String name, double price, String accessCode, String type) {
        super(name, price,accessCode, type);
    }


    @Override
    public void dispenseMessage() {
        System.out.println("Munch Munch, Yum!");
    }
}
