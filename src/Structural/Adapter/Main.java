package Structural.Adapter;

public class Main {
    public static void main(String[] args) {
        PaymentGateway rajorpayGateway = new RazorpayAdapter();
        PaymentGateway payuGateway = new PayUGateway();
        CheckoutService checkoutService = new CheckoutService(rajorpayGateway);
        checkoutService.checkout("orderd1223", 234.00);
    }
}
