package com.nomnomcu.main;


import com.nomnomcu.adapter.CashPayment;
import com.nomnomcu.adapter.CryptoPaymentAdapter;
import com.nomnomcu.adapter.Payment;
import com.nomnomcu.adapter.TransferPaymentAdapter;
import com.nomnomcu.factory.ConfectioneryFactory;
import com.nomnomcu.model.Confectionery;
import com.nomnomcu.singleton.TransactionRepository;

import java.util.List;
import java.util.Scanner;

public class Main {
    
    private final Scanner sc = new Scanner(System.in);
    private final TransactionRepository repository = TransactionRepository.getInstance();

    public Main() {
        int choice;
        do {
            displayMenu();
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                choice = -1;
            } finally {
                sc.nextLine();
            }

            switch (choice) {
                case 1: bakeConfectionery(); break;
                case 2: viewConfectioneryOrder(); break;
                case 3: System.out.println("Thank you for using nomnom service!"); break;
                default: System.out.println("Invalid choice, please try again."); break;
            }
        } while (choice != 3);
    }

    private void displayMenu() {
        System.out.println("\nNom Nom Co.");
        System.out.println("===========");
        System.out.println("1. Bake Confectionery");
        System.out.println("2. View Confectionery Order");
        System.out.println("3. Exit");
        System.out.print(">> ");
    }

    private void bakeConfectionery() {
        String type, name, softness, addTopping, topping = null, paymentType;
        double price;

        do {
            System.out.print("Input confectionery type [Cupcake | Tart] (case sensitive): ");
            type = sc.nextLine();
        } while (!type.equals("Cupcake") && !type.equals("Tart"));

        do {
            System.out.print("Input confectionery name [length between 5 - 15]: ");
            name = sc.nextLine();
        } while (name.length() < 5 || name.length() > 15);

        do {
            System.out.print("Input confectionery softness [Fluffy | Medium | Hard] (case sensitive): ");
            softness = sc.nextLine();
        } while (!softness.equals("Fluffy") && !softness.equals("Medium") && !softness.equals("Hard"));
        
        do {
            System.out.print("Adding additional topping [Y | N] (case sensitive): ");
            addTopping = sc.nextLine();
        } while (!addTopping.equals("Y") && !addTopping.equals("N"));

        if (addTopping.equals("Y")) {
            do {
                System.out.print("Input topping [length between 1 - 10]: ");
                topping = sc.nextLine();
            } while (topping.length() < 1 || topping.length() > 10);
        }

        do {
            System.out.print("Input confectionery price [10.0 - 50.0]: ");
            try {
                price = sc.nextDouble();
            } catch (Exception e) {
                price = 0;
            } finally {
                sc.nextLine();
            }
        } while (price < 10.0 || price > 50.0);

        do {
            System.out.print("Input payment type [Cash | Transfer | Crypto] (case sensitive): ");
            paymentType = sc.nextLine();
        } while (!paymentType.equals("Cash") && !paymentType.equals("Transfer") && !paymentType.equals("Crypto"));

        Confectionery newConfectionery = ConfectioneryFactory.createConfectionery(type, name, softness, topping, price, paymentType);

        Payment paymentProcessor = null;
        if (paymentType.equals("Cash")) {
            paymentProcessor = new CashPayment();
        } else if (paymentType.equals("Transfer")) {
            paymentProcessor = new TransferPaymentAdapter();
        } else if (paymentType.equals("Crypto")) {
            paymentProcessor = new CryptoPaymentAdapter();
        }

        if (newConfectionery != null && paymentProcessor != null) {
            double finalPrice = paymentProcessor.calculateTotalPrice(newConfectionery.getBasePrice());
            String paymentDetails = paymentProcessor.generatePaymentDetails();
            
            newConfectionery.setFinalPrice(finalPrice);
            newConfectionery.setPaymentDetails(paymentDetails);

            repository.addTransaction(newConfectionery);

            System.out.println("\nConfectionery Baked!");
        } else {
            System.out.println("\nFailed to bake confectionery. Please try again.");
        }
        System.out.println("Press enter to continue...");
        sc.nextLine();
    }

    private void viewConfectioneryOrder() {
        List<Confectionery> transactions = repository.getTransactions();

        if (transactions.isEmpty()) {
            System.out.println("\nNo Confectionery Yet...");
        } else {
            System.out.println("\nList of Confectioneries");
            System.out.println("=======================");
            for (int i = 0; i < transactions.size(); i++) {
                Confectionery c = transactions.get(i);
                System.out.println("Transaction no. " + (i + 1));
                System.out.println("Name         : " + c.getName() + " (" + c.getType() + ")");
                System.out.println("Softness     : " + c.getSoftness());
                System.out.println("Topping      : " + c.getTopping());

                if (c.getPaymentType().equals("Cash")) {
                    System.out.printf("Price        : $%.2f\n", c.getFinalPrice());
                } else if (c.getPaymentType().equals("Transfer")) {
                    System.out.printf("Price        : $%.2f with Account Number: %s\n", c.getFinalPrice(), c.getPaymentDetails());
                } else if (c.getPaymentType().equals("Crypto")) {
                    System.out.printf("Price        : ADA %.2f with Address: %s\n", c.getFinalPrice(), c.getPaymentDetails());
                }
                System.out.println("-------------------------------------------------");
            }
        }
        System.out.println("Press enter to continue...");
        sc.nextLine();
    }

    public static void main(String[] args) {
        new Main();
    }
}