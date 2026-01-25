package Creational.DependencyInjection;

public class UserService {
    // Dependency held as an interface, promoting loose coupling
    private final NotificationService notificationService;

    // Constructor Injection: forces the caller to supply the dependency up-front
    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void register(String user) {
        System.out.println("User registered");
        notificationService.send(user);
    }
}
