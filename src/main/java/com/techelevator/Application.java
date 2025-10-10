package com.techelevator;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
                Product temp = new Product(inputArray[1], Double.parseDouble(inputArray[2]), inputArray[0], inputArray[3]);
                productList.add(temp);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
        VendingMachine vm = new VendingMachine(0, productList);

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
