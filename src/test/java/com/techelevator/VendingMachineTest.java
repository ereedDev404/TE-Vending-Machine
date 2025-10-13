package com.techelevator;

import com.techelevator.VendingMachine;
import com.techelevator.Product;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VendingMachineTest {

    static NumberFormat nF = NumberFormat.getCurrencyInstance(Locale.US);
    String balance = "0";
    List<Product> productList;
    String name = "";
    String price = "0";
    String accessCode = "";
    String type = "";

    private VendingMachine sut = new VendingMachine(balance, productList);
    private Product sut2 = new Product(name, price, accessCode, type);

    @BeforeEach
    public void setup(){
        sut = null;
    }

@Test
    public void give_change_happy_path(){
        VendingMachine vm = new VendingMachine("2.16", productList);
    String actual = vm.giveChange();
    assertEquals("Quarters: 8|Dimes: 1|Nickels: 1|Pennies: 1", actual);
}

    @Test
    public void zero_balance_give_change(){
        VendingMachine vm = new VendingMachine("0", productList);
        String actual = vm.giveChange();
        assertEquals("Balance is zero, no change is owed.", actual);
    }

    @Test
    public void dispense_happy_path() {
        List<Product> productList = new ArrayList<>();
        Product chip1 = new Product("chip1", "1.50", "A1", "Chip");
        Product chip2 = new Product("chip2", "2.50", "A2", "Chip");
        Product chip3 = new Product("chip3", "3.50", "A3", "Chip");
        productList.add(chip1);
        productList.add(chip2);
        productList.add(chip3);
        VendingMachine vm = new VendingMachine("2.00", productList);
        String accessCode = "A2";
        String actual = vm.dispense(accessCode);
        assertEquals("chip2|$2.50\nCurrent Balance: -$0.50", actual);
        //input.getName() + "|" + input.getPrice() + "\n" + "Current Balance: " + getBalance()
    }

    @Test
        public void append_log_happy_path(){
       VendingMachine vm = new VendingMachine("2.00", productList);
        BigDecimal newBalance = new BigDecimal(balance);
       String message= "Cheetos";
       BigDecimal inputMoney = new BigDecimal(2.00);
       BigDecimal outputMoney = new BigDecimal(3.00);
       String dateTimeForOutput = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm:ss a"));

       String expected = dateTimeForOutput + " " + message + " " + nF.format(inputMoney) + " " + nF.format(outputMoney);
       String actual = vm.appendLog("Cheetos", inputMoney, outputMoney);

       Assertions.assertEquals(expected, actual);
        }

    }

