package Behavioural.Strategy;

public class NearestDriverStrategy implements MatchStrategy{
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching with the nearest available driver to " + riderLocation);
        // Distance-based matching logic
    }
}
