package com.supermarket.app;

public class Category extends Product {
    private String categoryName;

    public Category(String name, double price, int quantity, String categoryName) {
        super(name, price, quantity);
        this.categoryName = categoryName;
    }

    public String getCategoryName() { return categoryName; }

    @Override
    public void display() {
        System.out.println(getCategoryName() + ": " + getName() + " - ₹" + getPrice() + " (" + getQuantity() + " in stock)");
    }
}