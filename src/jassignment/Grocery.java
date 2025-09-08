package jassignment;

public class Grocery extends Product {
    private String expiryDate;
    private String unitType;
    private boolean isPerishable;
    private String brand;
    public Grocery(int id, String name, double basePrice, int stockQty,
                   String expiryDate, String unitType, boolean isPerishable, String brand) {
        super(id, name, basePrice, stockQty);
        this.expiryDate = expiryDate;
        this.unitType = unitType;
        this.isPerishable = isPerishable;
        this.brand = brand;
    }
    @Override
    public double finalPrice() {
        if (isPerishable) return getBasePrice() * 0.95; // 5% off
        return getBasePrice();
    }
    public String getExpiryDate() { return expiryDate; }
    public String getUnitType() { return unitType; }
    public boolean isPerishable() { return isPerishable; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    @Override
    public String toString() {
        return super.toString() + " | Exp: " + expiryDate + " | Unit: " + unitType + " | Brand: " + brand;
    }
}
