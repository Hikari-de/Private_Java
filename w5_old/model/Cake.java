package model;

import java.time.LocalDate;

public abstract class Cake extends Product implements Perishable {
    private String brand;
    private String flavor;
    private int calories;
    private LocalDate expiryDate;

    public Cake(String id, String name, double price, int stock,
                String brand, String flavor, int calories, LocalDate expiryDate) {
        super(id, name, price, stock);
        this.brand = brand;
        this.flavor = flavor;
        this.calories = calories;
        this.expiryDate = expiryDate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    @Override
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    // Loại bánh: lớp con cụ thể quyết định
    public abstract String getCakeType();

    // Luật giá chung cho mọi loại bánh
    @Override
    public boolean isExpensive() {
        return getPrice() > 100000;
    }

    @Override
    public String toString() {
        return super.toString() + " | type: " + getCakeType() + " | brand: " + brand
                + " | flavor: " + flavor + " | calories: " + calories;
    }
}
