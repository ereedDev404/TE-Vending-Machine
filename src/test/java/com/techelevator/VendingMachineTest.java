package com.techelevator;

import com.techelevator.VendingMachine;
import com.techelevator.Product;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class VendingMachineTest {

    double balance = 0;
    List<Product> productList;
    String name;
    double price;
    String accessCode;

    private VendingMachine sut = new VendingMachine(balance, productList);
    private Product sut2 = new Product(name, price, accessCode);

    @BeforeEach
    public void setup(){
        sut = null;
    }

@Test
    public void happy_path_display_list(){
    VendingMachine sut = new VendingMachine(balance, productList);
    Product sut2 = new Product(name, price, accessCode);

    List<Product> productList = new ArrayList<>();


    Product product = new Product("Cheetos", 2.50, "A1");
    VendingMachine vending = new VendingMachine(3.00, productList);

    String expected = sut2.getAccessCode() + "|" + sut2.getName() + "|" + sut2.getPrice();

    // Act
    String result = sut.displayList();

    // Assert
    Assertions.assertEquals(expected, result);

}

}
