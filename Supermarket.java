package com.supermarket.app;

import java.util.ArrayList;

public class Supermarket {
    private ArrayList<Product> inventory = new ArrayList<>();

    public void addProduct(Product p) {
        inventory.add(p);
    }

    public void showInventory() {
        System.out.println("📦 Supermarket Inventory:");
        for (Product p : inventory) {
            p.display();
        }
    }

    public Product findProduct(String name) {
        for (Product p : inventory) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
}