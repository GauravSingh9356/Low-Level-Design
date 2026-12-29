package Behavioural.State;

public class PreparingState implements OrderState{
    public void next(OrderContext context) {
        context.setState(new OutOfDelieveryState());
        System.out.println("Order is out for delivery.");
    }

    public void cancel(OrderContext context) {
        context.setState(new CancelState());
        System.out.println("Order has been cancelled.");
    }

    public String getStateName() {
        return "PREPARING";
    }
}
