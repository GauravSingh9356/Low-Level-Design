package Creational.Factory;

public class Air implements Logistics{

    @Override
    public void send() {
        System.out.println("Sending logistics using Air mode");
    }
}
