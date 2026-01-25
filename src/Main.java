import Creational.AbstractFactory.CheckoutService;
import Creational.AbstractFactory.IndiaFactory;
import Creational.AbstractFactory.USFactory;
import Creational.Builder.BurgerMeal;
import Creational.Factory.LogisticsService;
import Creational.Singleton.DatabaseConnector;
import Deadlock.BankAccount;
import Deadlock.TransferTask;

import java.security.PublicKey;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException, CloneNotSupportedException {

        // Singleton Design Pattern
        DatabaseConnector databaseConnector1 = DatabaseConnector.getInstance();
        databaseConnector1.printMessage();

        DatabaseConnector databaseConnector2 = DatabaseConnector.getInstance();
        databaseConnector2.printMessage();


        DatabaseConnector databaseConnector3 = DatabaseConnector.getInstance();
        databaseConnector3.printMessage();

        // Factory Design Pattern
        LogisticsService logisticsService = new LogisticsService();
        logisticsService.send("air");


        // Builder Design Pattern
        BurgerMeal burgerMeal = new BurgerMeal.BurgerBuilder("wheat", "veg").build();
        BurgerMeal burgerMealWithCheeseAndToppings = new BurgerMeal.BurgerBuilder("wheat", "veg").withCheese(true).withToppings(List.of("fries")).build();

        // Abstract Factory Design Pattern
        // Using Razorpay in India
        CheckoutService indiaCheckout = new CheckoutService(new IndiaFactory(), "razorpay");
        indiaCheckout.completeOrder(1999.0);

        System.out.println("---");

        // Using PayPal in US
        CheckoutService usCheckout = new CheckoutService(new USFactory(), "paypal");
        usCheckout.completeOrder(49.99);

        // Deadlock example And Solution
        // Without the bankAccountId, it will be causing the deadlock because T1 picks from (A) while T2 picks it's from (B)
        // Now T1 is waiting for it's to (B) while T2 is waiting for it's to (A).
        // So here T1 (A) -> B while T2(B) -> A ----- DEADLOCK
        // Here we solved it by adding the bankAccountId so and sort it in TransferTask to make always linear
        // By sorting it in TransferTask run method we are making sure only on one object lock is picked up
        // For ex: T1 comes and picks A, T2 comes and tries to pick A only why?
        // because we have kept lock on bankAccounts[0] -> this always makes sure no matter what A will be always be locked before doing anything
        // This means T2 waits for T1 to complete and then T2 executes it's work

        BankAccount A = new BankAccount("A", 100, 1);
        BankAccount B = new BankAccount("B", 200, 2);

        Thread thread1 = new Thread(new TransferTask(A, B, 50));
        Thread thread2 = new Thread(new TransferTask(B, A, 150));

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
        System.out.println("Transaction is completed!");


    }
}