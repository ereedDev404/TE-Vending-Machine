package com.techelevator;

import java.io.*;
import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Application {
    //create format for displayed currency values
    static NumberFormat nF = NumberFormat.getCurrencyInstance(Locale.US);

	public static void main(String[] args) {
        //create vending machine inventory
        List<Product> productList = new ArrayList<>();

        //read vending machine inventory from vendingmachine.csv
        File inputFile = new File("vendingmachine.csv");
        try (Scanner input = new Scanner(inputFile)) {
            while (input.hasNextLine()) {
                String[] inputArray = input.nextLine().split("\\|");
                Product temp = new Product(inputArray[1], inputArray[2], inputArray[0], inputArray[3]);
                productList.add(temp);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
        //initialize vending machine with inventory
        VendingMachine vm = new VendingMachine("0", productList);

        //user interface
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello, Welcome to the Vending Machine!");
        while (1 == 1) {
            //print start menu to user
            System.out.println("Please make a selection:");
            System.out.println("(1) Display Vending Machine Items");
            System.out.println("(2) Purchase");
            System.out.println("(3) Exit");
            String userInput = scanner.nextLine();
            if (userInput.equals("1")) {
                //display list of items in the vending machine
                System.out.println(vm.displayList());
            } else if (userInput.equals("2")) {
                //step into purchase menu
                while (1 == 1){
                    //print purchase menu to user
                    System.out.println("Please make a selection:");
                    System.out.println("Current Balance: " + nF.format(vm.getBalance()));
                    System.out.println("(1) Feed Money");
                    System.out.println("(2) Select Product");
                    System.out.println("(3) Finish Transaction");
                    String userInput2 = scanner.nextLine();
                    if (userInput2.equals("1")){
                        //prompt user to feed money into the machine
                        System.out.println("Please insert money.");
                        String feedIn = (scanner.nextLine());
                        vm.feedMoney(feedIn);
                    } else if (userInput2.equals("2")){
                        //prompt user to buy a product
                        String i;
                        do {
                            //display inventory
                            System.out.println(vm.displayList());
                            System.out.println("Please enter product code:");
                            String tempCode = scanner.nextLine();
                            //dispense selected item to user
                            i = vm.dispense(tempCode);
                            System.out.println(i);
                            //ensure that selected item is valid and in stock
                        } while (i.equals("This item is sold out!") || i.equals("This is not a valid code!"));
                    } else if (userInput2.equals("3")){
                        //give user change and exit to main menu
                        String change = vm.giveChange();
                        System.out.println(change);
                        if (!change.equals("Balance is negative, please add more money.")){
                            //if current balance is positive or zero, exit to main menu
                            break;
                        }
                    } else {
                        //prompt user for valid input
                        System.out.println("Invalid input!");
                    }
                }
            } else if (userInput.equals("3")) {
                //exit main menu loop and program
                break;
            } else if (userInput.equals("4")){
                //hidden option
                //create new sales report file and write the number of each item sold and total sales
                File salesReport = new File("SalesReport" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMddyyyyhmmssa")) + ".txt");
                BigDecimal totalSales = BigDecimal.valueOf(0);
                try (PrintWriter salesOutput = new PrintWriter(salesReport)) {
                    //print each item and quantity sold
                    for (Product input : productList) {
                        int tempQuantity = input.getSTARTING_QUANTITY() - input.getQuantity();
                        totalSales = totalSales.add((input.getPrice()).multiply(BigDecimal.valueOf(tempQuantity)));
                        salesOutput.println(input.getName() + "|" + tempQuantity);
                    }
                    //print total sales
                    salesOutput.println("\n**TOTAL SALES** " + nF.format(totalSales));
                } catch (FileNotFoundException e) {
                    System.out.println("Could not open file for writing.");
                }
            } else {
                //prompt user for valid input
                System.out.println("Invalid input!");
            }
        }
	}
}
