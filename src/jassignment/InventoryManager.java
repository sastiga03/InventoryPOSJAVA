package jassignment;

import java.util.*;
public class InventoryManager {
    private List<Product> productList = new ArrayList<>();
    private List<Product> dailySales = new ArrayList<>();
    private String storeName = "My Store";
    private String managerName = "Admin";
    public InventoryManager(String storeName, String managerName) {
        this.storeName = storeName;
        this.managerName = managerName;
    }
    public void addProduct(Product p) { productList.add(p); }

    public void removeProduct(int id) {
        productList.removeIf(p -> p.getId() == id);
    }

    public void updateStock(int id, int qty) {
        for (Product p : productList) {
            if (p.getId() == id) {
                p.addStock(qty);
            }
        }
    }

    public void generateBill(Map<Product, Integer> cart) {
        double total = 0;
        System.out.println("\n--- Bill ---");
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double price = p.finalPrice() * qty;
            total += price;
            p.reduceStock(qty);
            dailySales.add(p);
            System.out.println(p.getName() + " x " + qty + " = " + price);
        }
        System.out.println("TOTAL: " + total);
    }

    public void lowStockReport() {
        System.out.println("\n--- Low Stock Report ---");
        boolean found = false;
        for (Product p : productList) {
            if (p.getStockQty() < 5) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("All products are sufficiently stocked.");
        }
    }


    public void dailySalesReport() {
        System.out.println("\n--- Daily Sales Report ---");
        for (Product p : dailySales) {
            System.out.println(p.getName() + " sold");
        }
    }

    public void showAllProducts() {
        System.out.println("\n--- Inventory ---");
        for (Product p : productList) {
            System.out.println(p);
        }
    }
}


