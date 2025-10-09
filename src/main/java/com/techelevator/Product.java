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

    public boolean decreaseQuantity(){
       boolean returnValue = true;
        if (quantity == 0){
            returnValue = false;
       } else {
            quantity = quantity - 1;
        }
        return returnValue;
    }


    // Method to override
    public void dispenseMessage() {
        System.out.println("Enjoy");
    }
}
