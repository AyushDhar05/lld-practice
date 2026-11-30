package trip;

public class SurgePricing implements PricingCalculator {
    private Double surge;

    public SurgePricing(Double surge) {
        this.surge = surge;
    }

    public double calculateFair(Trip trip) {
        return 150.0 * surge;
    }

}
