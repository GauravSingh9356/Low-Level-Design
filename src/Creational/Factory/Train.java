package Creational.Factory;

public class Train implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending logistics using Train mode");
    }
}
