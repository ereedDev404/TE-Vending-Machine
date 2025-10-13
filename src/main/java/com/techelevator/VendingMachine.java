package com.techelevator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class VendingMachine {
    private BigDecimal balance;
    private List<Product> productList = new ArrayList<>();
    NumberFormat nF = NumberFormat.getCurrencyInstance(Locale.US);

    public VendingMachine(String balance, List<Product> productList) {
        this.balance = new BigDecimal(balance);
        this.productList = productList;
    }


    public BigDecimal getBalance() {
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
            output += input.getAccessCode() + "|" + input.getName() + "|" + nF.format(input.getPrice()) + "|" + tempQuantity + "\n";
        }
        return output;
    }

    public BigDecimal feedMoney(String moneyInserted) {
        BigDecimal input = new BigDecimal(moneyInserted);
        balance = balance.add(input);
        appendLog("FEED MONEY:", input, balance);
        return getBalance();
    }

    public String dispense(String accessCode) {
        for (Product input : productList) {
            if (accessCode.equals(input.getAccessCode())) {
                if (input.getQuantity() == 0) {
                    return "This item is sold out!";
                }
                input.decreaseQuantity();
                balance = balance.subtract(input.getPrice());
                input.dispenseMessage();
                appendLog(input.getName() + " " + input.getAccessCode(), input.getPrice(), balance);
                return input.getName() + "|" + nF.format(input.getPrice()) + "\n" + "Current Balance: " + nF.format(getBalance());
            }
        }
        return "This is not a valid code!";
    }

    public String giveChange() {
        int[] output = new int[4];
        int cents = (balance.multiply(BigDecimal.valueOf(100)).intValue());
        if (cents > 0) {
            appendLog("GIVE CHANGE:", balance, BigDecimal.valueOf(0));
            output[0] = cents / 25;
            cents %= 25;
            output[1] = cents / 10;
            cents %= 10;
            output[2] = cents / 5;
            cents %= 5;
            output[3] = cents;
            balance = BigDecimal.valueOf(0);
            return "Quarters: " + output[0] + "|Dimes: " + output[1] +
                    "|Nickels: " + output[2] + "|Pennies: " + output[3];
        } else if (cents == 0){
            return "Balance is zero, no change is owed.";
        } else {
            return "Balance is negative, please add more money.";
        }
    }

    public String appendLog(String message, BigDecimal inputMoney, BigDecimal outputMoney) {
        File logFile = new File("Log.txt");
        try (
                FileOutputStream fileOutStream = new FileOutputStream(logFile, true);
                PrintWriter logOutput = new PrintWriter(fileOutStream)
        ) {
            String dateTimeForOutput = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm:ss a"));
            String output = dateTimeForOutput + " " + message + " " + nF.format(inputMoney) + " " + nF.format(outputMoney);
            logOutput.println(output);
            return output;
        } catch (IOException e) {
            System.out.println("Could not open log file.");
            return "Could not open log file.";
        }
    }
}
