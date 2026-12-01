package model;

import java.time.LocalDate;

public class BirthdayCake extends Cake {
    private String message; // dòng chữ viết trên bánh

    public BirthdayCake(String id, String name, double price, int stock,
            String brand, String flavor, int calories, String message, LocalDate expiryDate) {
        super(id, name, price, stock, brand, flavor, calories, expiryDate);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message, LocalDate expiryDate) {
        this.message = message;
    }

    @Override
    public String getCakeType() {
        return "Birthday cake";
    }

    @Override
    public String toString() {
        return super.toString() + " | message: " + message;
    }
}
