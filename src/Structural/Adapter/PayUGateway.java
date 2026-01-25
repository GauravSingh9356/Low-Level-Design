package Structural.Adapter;

public class PayUGateway implements PaymentGateway{
    @Override
    public void pay(String orderId, double amount) {
        System.out.println("Payment completed for orderId " + orderId + " with amount "+ amount + " using PayUGateway");
    }
}
