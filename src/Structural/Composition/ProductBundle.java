package Structural.Composition;

import java.util.ArrayList;
import java.util.List;

public class ProductBundle implements CartItem {
    private String bundleName;
    private List<CartItem> cartItems = new ArrayList<>();

    public ProductBundle(String bundleName) {
        this.bundleName = bundleName;
    }

    public void addItem(CartItem cartItem) {
        this.cartItems.add(cartItem);
    }
    @Override
    public double getPrice() {
        double total = 0;
        for (CartItem cartItem : cartItems) {
            total+=cartItem.getPrice();
        }
        return total;
    }

    @Override
    public void display(String item) {
        for (CartItem cartItem : cartItems) {
            cartItem.display(item);
        }
    }
}
