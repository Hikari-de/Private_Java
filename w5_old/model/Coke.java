package model;

import java.time.LocalDate;

public class Coke extends Drink {
    private boolean sugarFree; // true = Coca Zero

    public Coke(String id, String name, double price, int stock, int volumeMl, boolean sugarFree, LocalDate expiryDate) {
        super(id, name, price, stock, volumeMl, expiryDate);
        this.sugarFree = sugarFree;
    }

    public boolean isCarbonated() {
        return true;
    }

    @Override
    public boolean isSugarFree() {
        return sugarFree;
    }

    @Override
    public String toString() {
        return super.toString() + " | carbonated";
    }
}
