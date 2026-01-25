package Creational.DependencyInjection;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService(new EmailNotificationService());
        userService.register("Gaurav");
    }
}
