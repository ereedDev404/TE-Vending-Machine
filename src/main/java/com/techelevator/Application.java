package com.techelevator;

import java.io.*;
import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Application {

	public static void main(String[] args) {
        /*
        List<Product> productList = new ArrayList<>();
        Chip chip1 = new Chip("chip1", 1.50, "A1");
        Chip chip2 = new Chip("chip2", 2.50, "A2");
        Chip chip3 = new Chip("chip3", 3.50, "A3");
        productList.add(chip1);
        productList.add(chip2);
        productList.add(chip3);
        VendingMachine vm = new VendingMachine(0, productList);
        System.out.println(vm.displayList());
        */
        Application app = new Application();

        //get vending machine inventory
        List<Product> productList = new ArrayList<>();
        String tempAccessCode;
        String tempName;
        double tempPrice;
        double tempType;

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
        VendingMachine vm = new VendingMachine("0", productList);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello, Welcome to the Vending Machine!");
        while (1 == 1) {
            System.out.println("Please make a selection:");
            System.out.println("(1) Display Vending Machine Items");
            System.out.println("(2) Purchase");
            System.out.println("(3) Exit");
            String userInput = scanner.nextLine();
            if (userInput.equals("1")) {
                System.out.println(vm.displayList());
            } else if (userInput.equals("2")) {
                while (1 == 1){

                    System.out.println("Please make a selection:");
                    System.out.println("Current Balance:" + vm.getBalance());
                    System.out.println("(1) Feed Money");
                    System.out.println("(2) Select Product");
                    System.out.println("(3) Finish Transaction");
                    String userInput2 = scanner.nextLine();
                    if (userInput2.equals("1")){
                        System.out.println("Please insert money.");
                        double feedIn = Double.parseDouble(scanner.nextLine());
                        vm.feedMoney(feedIn);
                        //vm.appendLog();
                        // UPDATE LATER
                    } else if (userInput2.equals("2")){
                        String i = "";
                        do {
                            System.out.println(vm.displayList());
                            System.out.println("Please enter product code:");
                            String tempCode = scanner.nextLine();
                            i = vm.dispense(tempCode);
                            System.out.println(i);
                            if (!(i.equals("This item is sold out!") || i.equals("This is not a valid code!"))) {

                            }
                        } while (i.equals("This item is sold out!") || i.equals("This is not a valid code!"));
                    } else if (userInput2.equals("3")){
                       String change = vm.giveChange();
                        System.out.println(change);
                        if (!change.equals("Balance is negative, please add more money.")){
                            break;
                        }
                    } else {
                        System.out.println("Invalid input!");
                    }
                }
            } else if (userInput.equals("3")) {
                break;
            } else if (userInput.equals("4")){
                File salesReport = new File("SalesReport" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMddyyyyhmmssa")) + ".txt");
                //File salesReport = new File("SalesReport.txt");
                BigDecimal totalSales = BigDecimal.valueOf(0);
                try (PrintWriter salesOutput = new PrintWriter(salesReport)) {
                    for (Product input : productList) {
                        int tempQuantity = 5 - input.getQuantity();
                        totalSales = input.getPrice().multiply(BigDecimal.valueOf(tempQuantity));
                        salesOutput.println(input.getName() + "|" + tempQuantity);
                    }
                    salesOutput.println("\n**TOTAL SALES** " + totalSales);
                } catch (FileNotFoundException e) {
                    System.out.println("Could not open file for writing.");
                }
            } else {
                System.out.println("Invalid input!");
            }
        }




        //display main menu loop
            //(1) Display items
            //(2) Purchase
                //(1) Feed money
                //(2) Select Product
                //(3) Finish transaction
            //(3) Exit
            //(4) Sales report
	}
}
