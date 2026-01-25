package Creational.Factory;

public class Bus implements Logistics{
    @Override
    public void send() {
        System.out.println("Sending logistics using bus mode");
    }
}
