package Structural.Composition;

public class Product implements CartItem {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String item) {
        System.out.println(name);
    }
}
