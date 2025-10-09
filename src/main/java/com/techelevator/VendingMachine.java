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

    public void displayList() {
        for (Product input : productList) {
            System.out.println();
        }
    }
}
