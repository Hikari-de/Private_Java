package model;

public class BankPaymentService implements PaymentService {
    @Override
    public void pay(String orderId) {
        System.out.println("Your product " + orderId + " was paid successfully via HitBank. Thank you for your purchase!");
    }
}
