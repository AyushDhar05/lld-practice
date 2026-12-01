package trip;

public class FlatPricing implements PricingCalculator {

    @Override
    public double calculateFare(Trip trip) {
        return 150.0d;
    }
}