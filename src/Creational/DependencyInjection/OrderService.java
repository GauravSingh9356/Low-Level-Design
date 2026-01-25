package Creational.DependencyInjection;

import Structural.Facade.NotificationService;
import Structural.Facade.PaymentService;

public class OrderService {
    private InventoryService inventory;
    private PaymentService payment;
    private NotificationService notification;

    // Constructor Injection - Dependencies are injected through the constructor
    public OrderService(InventoryService inventory,
                         PaymentService payment,
                         NotificationService notification) {
        this.inventory = inventory;
        this.payment = payment;
        this.notification = notification;
    }

    public void checkout(Order order) {
        inventory.blockItems(order);
        payment.process(order);
        notification.sendConfirmation(order);
    }
}
