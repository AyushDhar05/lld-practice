package trip;

public class Main {
    public static void main (String[] args) {
        // System.out.println("hello world");
        PricingCalculator pricingCalculator = new FlatPricing();
        TripService tripService = new TripService(pricingCalculator);

        try {
            Trip trip1 = tripService.requestTrip(new Rider("1", "R1"), new Location("London"), new Location("Tokyo"));
            tripService.assignDriver(trip1.getId(), new Driver("D1", "dr1"));
            tripService.startTrip(trip1.getId());
            Double fair1 = tripService.completeTrip(trip1.getId());
            System.out.println("Fair for Trip1 is: " + fair1);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Something went wrong");
        }


    }
}
