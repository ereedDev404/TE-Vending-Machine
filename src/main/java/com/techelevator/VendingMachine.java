package com.techelevator;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    private double balance;
    private List<Product> productList = new ArrayList<>();

    public VendingMachine(double balance, List<Product> productList) {
        this.balance = balance;
        this.productList = productList;
    }


    public double getBalance() {
        return balance;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public String displayList() {
        String tempQuantity;
        String output = "";
        for (Product input : productList) {
            if (input.getQuantity() == 0) {
                tempQuantity = "SOLD OUT";
            } else {
                tempQuantity = "" + input.getQuantity();
            }
            //System.out.println(input.getAccessCode() + "|" + input.getName() + "|" + input.getPrice() + "|" + tempQuantity);
            output += input.getAccessCode() + "|" + input.getName() + "|" + input.getPrice() + "|" + tempQuantity + "\n";
        }
        return output;
    }


}
