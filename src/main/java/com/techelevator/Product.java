package com.techelevator;

import java.math.BigDecimal;

public class Product {
    private String name;
    private String type;
    private BigDecimal price;
    private int quantity;
    private String accessCode;

    private final int STARTING_QUANTITY = 5;

    public Product(String name, String price, String accessCode, String type) {
        this.name = name;
        this.price = new BigDecimal(price);
        this.accessCode = accessCode;
        this.type = type;
        quantity = STARTING_QUANTITY;
    }

    public int getSTARTING_QUANTITY() {
        return STARTING_QUANTITY;
    }

    public String getType() {
        return type;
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

    public BigDecimal getPrice() {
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
        if (type.equals("Chip")) {
            System.out.println("Crunch Crunch, Yum!");
        } else if (type.equals("Beverage")) {
            System.out.println("Glug Glug, Yum!");
        } else if (type.equals("Candy")) {
            System.out.println("Munch Munch, Yum!");
        } else if (type.equals("Gum")) {
            System.out.println("Chew Chew, Yum!");
        } else {
            System.out.println("Enjoy");
        }
    }
}
