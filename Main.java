package com.supermarket.app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Supermarket market = new Supermarket();

        market.addProduct(new Category("Milk", 50, 20, "Dairy"));
        market.addProduct(new Category("Bread", 30, 15, "Bakery"));
        market.addProduct(new Category("Apples", 80, 10, "Fruits"));

        Scanner sc = new Scanner(System.in);
        System.out.println("🛒 Welcome to SecureSupermarket");

        while (true) {
            System.out.println("\n1. View Inventory\n2. Purchase Product\n3. Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                market.showInventory();
            } else if (choice == 2) {
                System.out.print("Enter product name: ");
                String name = sc.nextLine();
                Product p = market.findProduct(name);
                if (p == null) {
                    System.out.println("❌ Product not found.");
                } else {
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    Transaction.purchase(p, qty);
                }
            } else if (choice == 3) {
                System.out.println("👋 Thank you for visiting!");
                break;
            } else {
                System.out.println("❌ Invalid choice.");
            }
        }
    }
}
