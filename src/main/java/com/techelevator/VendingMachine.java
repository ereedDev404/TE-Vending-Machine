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

    /**
     * BUILT CONSTRUCTOR
     * @param balance
     * @param productList
     */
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

    /**
     * DISPLAY LIST METHOD: method to display the list of the products/prices/quantity in Vending Machine to user.
     * String was created to hold quantity of the product.
     * String was created to hold what is returned to the user.
     * Loop through the product list, and if the quantity of a product == 0, display "SOLD OUT" to the user.
     * If not, hold the quantity.
     * String for return concatenates access code, product name, price, and updated quantity.
     * @return calls that string.
     */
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

    /**
     * FEED MONEY METHOD: method to add money to vending machine, log it, and output an updated balance.
     * @param moneyInserted
     * check if moneyInserted is a positive integer
     * created a variable for the money inserted to hold as a Big Decimal.
     * added the amount inserted to the original balance.
     * logged this action in our log file using the appendLog method.
     * @return updated balance.
     */
    public BigDecimal feedMoney(String moneyInserted) {
        try {
            BigDecimal input = new BigDecimal(moneyInserted);
            if (input.compareTo(BigDecimal.valueOf(0)) == 1) {
                balance = balance.add(input);
                appendLog("FEED MONEY:", input, balance);
                return getBalance();
            }
            System.out.println("Invalid input, please enter a positive number.");
            return getBalance();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input, please enter a positive number.");
            return getBalance();
        }
    }

    /**
     * DISPENSE METHOD: method to dispense the product to the user, update quantity and balance.
     * @param accessCode of the product.
     * Loop through the product list to find the access code that matches the parameter.
     * Once found, if the quantity of that is 0, display to the user that the item is sold out.
     * If not, decrease the quantity of the product.
     * Subtract the price of the product from the current balance.
     * Show the user the display message, that varies depending on the product type.
     * Logged this action in the log file using the appendLog method.
     * @returns String with name of product, price paid, updated balance.
     * If the access code does not exist, return "This is not a valid code" to user.
     */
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

    /**
     * GIVE CHANGE METHOD: Method to give change to the user in the form of coins, giving the least amount of coins back possible.
     * Created an array that holds quarter, dime, nickel, and penny amounts.
     * Created an int variable that grabs the value of the balance and changes it into cents.
     * If the cent amount is greater than 0, we divide the cents by quarter value (25) to get quarter amount and store it in an array spot;
     * We then check with the modulus to see what our remainder is.
     * From that remainder, we repeat those steps to then check for dimes, nickels, and pennies.
     * The balance then is 0.
     * @return how many quarters, nickels, dimes, and pennies are given to the user.
     * If cents == 0, user is given a message that no change is owed.
     * If else, user is instructed to add more money.
     */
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

    /**
     * APPEND LOG METHOD: Creating a log for each action taken in the vending machine application.
     * @param message: The action that was taken to log.
     * @param inputMoney: The money that was inputted into the vending machine.
     * @param outputMoney: The remaining balance after action was taken.
     * Create a new file variable with the name of the file.
     * Attempt to call new File Output Stream to add to an existing file without overwriting, and a Print Writer to write to the file.
     * Grabbed the current time of the action taking place.
     * Then created a string with all the input to be added to the file. (date, action taken, input money, and money after action.
     * That string was then Print Written to the file.
     * Exceptions added if the file could not be open.
     * @return the string that was written to the file, or let the user know if the file could not be opened.
     */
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
