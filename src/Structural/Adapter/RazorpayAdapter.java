package Structural.Adapter;

public class RazorpayAdapter implements PaymentGateway{
    private RajorpayAPI rajorpayAPI;

    public RazorpayAdapter() {
        this.rajorpayAPI = new RajorpayAPI();
    }
    @Override
    public void pay(String orderId, double amount) {
        rajorpayAPI.makePayment(orderId, amount);
    }
}
