package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;





public static class searchInventoryMap {
    public static void main(String[] args) {
        System.out.println("---Product Inventory---\n");

        run();

        Scanner scanner = new Scanner(System.in);
        HashMap<String, Product> inventory = (HashMap<String, Product>) loadInventory("inventory.csv");

        if (inventory.isEmpty()) {
            System.out.println("No products loaded. Check your inventory.csv file.");
            return;
        }

        boolean searching = true;
        while (searching) {
            System.out.print("\nEnter product name to search: ");
            String searchName = scanner.nextLine();

            Product found = inventory.get(searchName);

            if (found != null) {
                System.out.println("Product found: " + found);
            } else {
                System.out.println("Product not found!");
            }

            System.out.print("Do you want to search again? (yes/no): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (!answer.equals("yes")) {
                searching = false;
            }
        }

        System.out.println("Goodbye!");
    }

    private static Map<String, Product> loadInventory(String filename) {
        Map<String, Product> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    map.put(name, new Product(id, name, (float) price));
                }
            }
            System.out.println("Inventory loaded: " + map.size() + " products.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return map;
    }
}


    public static void run() {
        while(true) {
            menu();
            menuSelector();
        }
    }

    public static void menu() {
        System.out.println("What do you want to do?\n" +
                "  1- List all products\n" +
                "  2- Lookup a product by its id\n" +
                "  3- Find all products within a price range\n" +
                "  4- Add a new product\n" +
                "  5- Quit the application\n");
    }

    public static void menuSelector() {
        ArrayList<Product> inventory = getInventory();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1:
                System.out.println();
                viewAll(inventory);
                break;
            case 2:
                //searchProductByID(inventory, id)
                break;
            case 3:
                //searchProductByPriceRange(inventory, startRange, endRange)
                break;
            case 4:
                //inventory = addProduct(inventory)
                break;
            case 5:
                scanner.close();
                System.exit(0);
                break;
            default:
                System.out.println("Incorrect option entered, try again");
        }

        System.out.println("\nPress ENTER to continue...\n");
        scanner.nextLine();

    }

    public static ArrayList<Product> getInventory() {
        ArrayList<Product> inventory = new ArrayList<Product>();
        // Unused Manual Product Creation
                    inventory.add(new Product(1234, "Cabin Air Filter", 17.00f));
                    inventory.add(new Product(1235, "Engine Oil 5W-30", 24.99f));
                    inventory.add(new Product(1236, "Brake Pads Set", 45.50f));
                    inventory.add(new Product(1237, "Windshield Wiper Blades", 19.95f));
                    inventory.add(new Product(1238, "Car Battery", 89.99f));inventory.add(new Product(1239, "Spark Plugs 4-Pack", 32.75f));


        try {
            BufferedReader bufReader = new BufferedReader(new FileReader("src/main/resources/inventory.csv"));

            String input;

            while((input = bufReader.readLine()) != null) {
                String[] tokens = input.split("\\|");

                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                float price = Float.parseFloat(tokens[2]);

                inventory.add(new Product(id, name, price));
            }

            bufReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return inventory;
    }

    public static void viewAll(ArrayList<Product> inventory) {
        for (Product inventoryItem : inventory) {
            displayProduct(inventoryItem);
        }
    }

    public static void displayProduct(Product p) {
        System.out.printf("Product: %d\n  Name: %s\n  Price: $%.2f\n\n", p.getId(), p.getName(), p.getPrice());
    }


