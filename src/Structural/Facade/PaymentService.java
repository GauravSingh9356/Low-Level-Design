package Structural.Facade;

import Creational.DependencyInjection.Order;

public class PaymentService {
    public void makePayment(String accountId, double amount) {
        System.out.println("Payment of ₹" + amount + " successful for account " + accountId);
    }

    public void process(Order order) {
    }
}
