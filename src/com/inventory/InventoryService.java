package com.inventory;

import java.util.ArrayList;

public class InventoryService {

    private ArrayList<Product> productList = new ArrayList<>();

    public void addProduct(Product product) {
        productList.add(product);
        System.out.println("Product added successfully!");
    }

    public void updateStock(int id, int newQuantity) {
        for (Product p : productList) {
            if (p.getId() == id) {
                p.setQuantity(newQuantity);
                System.out.println("Stock updated successfully!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    public void viewProducts() {
        if (productList.isEmpty()) {
            System.out.println("No products available.");
        } else {
            for (Product p : productList) {
                System.out.println(p);
            }
        }
    }

    public void lowStockAlert() {
        boolean found = false;
        for (Product p : productList) {
            if (p.getQuantity() < 5) {
                System.out.println("Low Stock Alert → " + p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low stock items.");
        }
    }
}

