package com.techelevator;

import com.techelevator.VendingMachine;
import com.techelevator.Product;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    public void give_change_happy_path(){
        VendingMachine vm = new VendingMachine(2.15, productList);
    String actual = vm.giveChange();
    assertEquals("Quarters: 8|Dimes: 1|Nickels: 1|Pennies: 1", actual);
}

    @Test
    public void zero_balance_give_change(){
        VendingMachine vm = new VendingMachine(0, productList);
        String actual = vm.giveChange();
        assertEquals("Balance is negative, please add more money.", actual);
    }

    @Test
    public void dispense_happy_path(){
        List<Product> productList = new ArrayList<>();
        VendingMachine vm = new VendingMachine(2.00, productList);
        String accessCode = "A1";
        String actual = vm.dispense(accessCode);
        assertEquals("This is not a valid code!", actual);



    }
}
