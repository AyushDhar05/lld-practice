package trip;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TripService {
    private final Map<String, Trip> allTrips; 
    private final PricingCalculator pricingCalculator;

    public TripService(PricingCalculator pricingCalculator) {
        this.allTrips = new HashMap<>();
        this.pricingCalculator = pricingCalculator;

    }

    public Trip requestTrip(Rider rider, Location pickUp, Location dropOff) {
        String id = UUID.randomUUID().toString();
        Trip trip = new Trip(id, rider, pickUp, dropOff);
        allTrips.put(id, trip);
        return trip;
    }

    public void assignDriver(String tripId, Driver driver) {
        Trip trip = this.getTripOrThrow(tripId);
        trip.assignDriver(driver);
    }

    public void startTrip(String tripId) {
        Trip trip = this.getTripOrThrow(tripId);
        trip.startTrip();
    }

    public double completeTrip(String tripId) {
        Trip trip = this.getTripOrThrow(tripId);
        return trip.completeTrip(pricingCalculator);
    }

    public void cancelTrip(String tripId) {
        Trip trip = this.getTripOrThrow(tripId);
        trip.cancelTrip();
    }

    private Trip getTripOrThrow(String tripId) {
        Trip trip = allTrips.get(tripId);
        if (trip == null) throw new IllegalArgumentException("No Trip with id: " +  tripId);
        return trip;
    }
    
}
