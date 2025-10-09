package com.techelevator;

public class Candy extends Product{
    public Candy(String name, double price, String accessCode) {
        super(name, price,accessCode);
    }


    @Override
    public void dispenseMessage() {
        System.out.println("Munch Munch, Yum!");
    }
}
