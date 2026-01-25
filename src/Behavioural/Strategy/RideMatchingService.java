package Behavioural.Strategy;

public class RideMatchingService {
    private MatchStrategy strategy;

    // Constructor injection of strategy
    public RideMatchingService(MatchStrategy strategy) {
        this.strategy = strategy;
    }

    // Setter injection for changing strategy dynamically
    public void setStrategy(MatchStrategy strategy) {
        this.strategy = strategy;
    }

    // Delegates the matching logic to the strategy
    public void matchRider(String location) {
        strategy.match(location);
    }
}
