package jassignment;

import java.util.*;

public class POSAppMain {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager("SuperMart", "Manager1");
        Product laptop = new Electronics(101, "Laptop", 50000, 10, 24, 18, "Computers", true);
        Product phone = new Electronics(102, "Smartphone", 30000, 15, 12, 12, "Mobiles", false);
        Product rice = new Grocery(201, "Rice", 50, 100, "2025-12-31", "kg", false, "IndiaGate");
        Product milk = new Grocery(202, "Milk", 40, 30, "2025-09-10", "litre", true, "Amul");

        manager.addProduct(laptop);
        manager.addProduct(phone);
        manager.addProduct(rice);
        manager.addProduct(milk);
          manager.showAllProducts();
        Map<Product, Integer> cart = new HashMap<>();
        cart.put(laptop, 1);
        cart.put(rice, 5);
        cart.put(milk, 2);
        manager.generateBill(cart);
        System.out.println("\n--- Discount Demo ---");
        System.out.println("Laptop after 10%: " + laptop.priceAfterDiscount(10));
        System.out.println("Phone with coupon SAVE20: " + phone.priceAfterDiscount("SAVE20"));
        manager.lowStockReport();
        manager.dailySalesReport();
    }
}

