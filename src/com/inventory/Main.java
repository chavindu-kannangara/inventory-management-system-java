package com.inventory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        InventoryService service = new InventoryService();

        while (true) {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. View Products");
            System.out.println("4. Low Stock Alert");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = scanner.nextInt();

                    service.addProduct(new Product(id, name, qty));
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int updateId = scanner.nextInt();

                    System.out.print("Enter New Quantity: ");
                    int newQty = scanner.nextInt();

                    service.updateStock(updateId, newQty);
                    break;

                case 3:
                    service.viewProducts();
                    break;

                case 4:
                    service.lowStockAlert();
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
