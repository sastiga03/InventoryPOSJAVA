package jassignment;

public class Electronics extends Product {
    private int warrantyMonths;
    private double gstRate;
    private String category;
    private boolean onSale;
    public Electronics(int id, String name, double basePrice, int stockQty,
                       int warrantyMonths, double gstRate, String category, boolean onSale) {
        super(id, name, basePrice, stockQty);
        this.warrantyMonths = warrantyMonths;
        this.gstRate = gstRate;
        this.category = category;
        this.onSale = onSale;
    }

    @Override
    public double finalPrice() {
        double price = getBasePrice() + (getBasePrice() * gstRate / 100);
        if (onSale) price *= 0.9; // extra 10% discount if on sale
        return price;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public double getGstRate() { return gstRate; }
    public String getCategory() { return category; }
    public boolean isOnSale() { return onSale; }
    public void setOnSale(boolean onSale) { this.onSale = onSale; }

    @Override
    public String toString() {
        return super.toString() + " | Warranty: " + warrantyMonths + "m | GST: " + gstRate + "%";
    }
}
