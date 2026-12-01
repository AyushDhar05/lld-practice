package trip;

public class SurgePricing implements PricingCalculator {
    private final double surge;

    public SurgePricing(double surge) {
        this.surge = surge;
    }

    public double calculateFare(Trip trip) {
        return 150.0 * surge;
    }

}
