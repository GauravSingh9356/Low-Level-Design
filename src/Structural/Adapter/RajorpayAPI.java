package Structural.Adapter;

// New external API with incompatiable interface
public class RajorpayAPI {
    void makePayment(String invoiceId, double amount){
        System.out.println("Payment succeeded with orderId " + invoiceId + " with amount "+ amount + " using RazorPay!");
    }
}
