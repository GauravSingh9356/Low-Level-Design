package Structural.Facade;

import Creational.DependencyInjection.Order;

public class NotificationService {
    public void sendBookingConfirmation(String userEmail) {
        System.out.println("Booking confirmation sent to " + userEmail);
    }

    public void sendConfirmation(Order order) {
    }
}
