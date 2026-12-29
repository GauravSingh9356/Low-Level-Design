package InterviewProblems.ParkingLot.Adapter;
import java.util.UUID;

public interface PaymentGatewayAdapter {
    boolean pay(UUID ticketId, double amount);
}