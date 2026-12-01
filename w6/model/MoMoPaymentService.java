package model;

public class MoMoPaymentService implements PaymentService {
    @Override
    public void pay(String orderId) {
        System.out.println("Your product " + orderId + " was paid successfully via MoMo. Thank you for your purchase!");
    }
}
