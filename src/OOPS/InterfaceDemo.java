package OOPS;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InterfaceDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> paymentMethods = new ArrayList<>(List.of("credit", "upi"));

        List<Double> amounts = new ArrayList<>();
        amounts.add(234.00);
        amounts.add(204.00);


        for (int j = 0; j < paymentMethods.size(); j++) {

            PaymentGateway payment = null;

            String method = paymentMethods.get(j);
            if (method.equalsIgnoreCase("credit")) {
                payment = new CreditCardPayment();
            }
            else if (method.equalsIgnoreCase("upi")) {
                payment = new UPIPayment();
            }

            payment.processPayment(amounts.get(j));
        }

        scanner.close();
    }

}



interface PaymentGateway {
    void processPayment(double amount);
}

class CreditCardPayment implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing credit card payment of %.2f%n", amount);
    }
}

class UPIPayment implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing UPI payment of %.2f%n", amount);
    }
}