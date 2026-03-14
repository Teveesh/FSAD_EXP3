package com.product;

import java.util.List;
import java.util.Scanner;

public class MenuApp {
    public static void main(String[] args) {
        ProductService service = new ProductService();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== PRODUCT MENU ===");
            System.out.println("1. Seed Sample Data");
            System.out.println("2. List All Products");
            System.out.println("3. Add Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Find Product By ID");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    service.seedData();
                    System.out.println("Sample data inserted.");
                    break;
                case 2:
                    List<Product> all = service.listAll();
                    print(all);
                    break;
                case 3:
                    Product p = readProduct(sc, false);
                    service.add(p);
                    System.out.println("Added.");
                    break;
                case 4:
                    System.out.print("Enter ID to update: ");
                    int uid = readInt(sc);
                    Product existing = service.getById(uid);
                    if (existing == null) {
                        System.out.println("Not found.");
                        break;
                    }
                    Product updated = readProduct(sc, true);
                    updated.setId(uid);
                    service.update(updated);
                    System.out.println("Updated.");
                    break;
                case 5:
                    System.out.print("Enter ID to delete: ");
                    int did = readInt(sc);
                    service.delete(did);
                    System.out.println("Deleted if existed.");
                    break;
                case 6:
                    System.out.print("Enter ID to find: ");
                    int fid = readInt(sc);
                    Product found = service.getById(fid);
                    if (found == null) {
                        System.out.println("Not found.");
                    } else {
                        System.out.println(found.getId() + " | " + found.getName() + " | " + found.getCategory() + " | " + found.getPrice() + " | " + found.getQuantity());
                    }
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a number: ");
        }
        return sc.nextInt();
    }

    private static Product readProduct(Scanner sc, boolean isUpdate) {
        if (isUpdate) {
            sc.nextLine();
        }
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Category: ");
        String category = sc.nextLine();
        System.out.print("Price: ");
        double price = readDouble(sc);
        System.out.print("Quantity: ");
        int qty = readInt(sc);
        sc.nextLine();
        return new Product(name, category, price, qty);
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Enter a decimal number: ");
        }
        return sc.nextDouble();
    }

    private static void print(List<Product> list) {
        for (Product p : list) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory() + " | " + p.getPrice() + " | " + p.getQuantity());
        }
    }
}
