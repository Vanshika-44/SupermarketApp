package com.supermarket.app;

public class Transaction {
    public static void purchase(Product product, int quantity) {
        if (quantity > product.getQuantity()) {
            System.out.println("❌ Not enough stock for " + product.getName());
        } else {
            double total = quantity * product.getPrice();
            product.reduceQuantity(quantity);
            System.out.println("✅ Purchased " + quantity + " x " + product.getName() + " for ₹" + total);
        }
    }
}