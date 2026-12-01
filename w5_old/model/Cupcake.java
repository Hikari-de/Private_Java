package model;

import java.time.LocalDate;

public class Cupcake extends Cake {
    private int piecesPerBox; // số bánh mỗi hộp

    public Cupcake(String id, String name, double price, int stock,
            String brand, String flavor, int calories, int piecesPerBox, LocalDate expiryDate) {
        super(id, name, price, stock, brand, flavor, calories, expiryDate);
        this.piecesPerBox = piecesPerBox;
    }

    public int getPiecesPerBox() {
        return piecesPerBox;
    }

    public void setPiecesPerBox(int piecesPerBox, LocalDate expiryDate) {
        this.piecesPerBox = piecesPerBox;
    }

    @Override
    public String getCakeType() {
        return "Cupcake";
    }

    @Override
    public String toString() {
        return super.toString() + " | pieces/box: " + piecesPerBox;
    }
}
