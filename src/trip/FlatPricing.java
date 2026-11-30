package trip;

public class FlatPricing implements PricingCalculator {

    @Override
    public double calculateFair(Trip trip) {
        return 150.0d;
    }
}