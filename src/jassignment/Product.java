package jassignment;

public abstract class Product {
    private int id;
    private String name;
    private double basePrice;
    private int stockQty;
    public Product(int id, String name, double basePrice, int stockQty) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stockQty = stockQty;
    }
    public int getId() {
    	return id; 
    	}
    public String getName() { 
    	return name;
    	}
    public double getBasePrice() { return basePrice; }
    public int getStockQty() { return stockQty; }

    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    public void setStockQty(int stockQty) {
    	this.stockQty = stockQty; 
    	}
    public void addStock(int qty) { 
    	this.stockQty += qty; 
    	}
    public void reduceStock(int qty) {
        if (qty <= stockQty) {
            this.stockQty -= qty;
        } 
        else {
            System.out.println("Not enough stock for " + name);
        }
    }
    public double priceAfterDiscount(double discountPercent) {
        return basePrice - (basePrice * discountPercent / 100);
    }
    public double priceAfterDiscount(String couponCode) {
        if (couponCode.equalsIgnoreCase("SAVE10")) return priceAfterDiscount(10);
        if (couponCode.equalsIgnoreCase("SAVE20")) return priceAfterDiscount(20);
        return basePrice;
    }
    public abstract double finalPrice();
    @Override
    public String toString() {
        return id + " | " + name + " | Price: " + basePrice + " | Stock: " + stockQty;
    }
}
