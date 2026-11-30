package trip;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TripService {
    private Map<String, Trip> allTrips; 
    private PricingCalculator pricingCalculator;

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
        if(!allTrips.containsKey(tripId)) {
            throw new IllegalArgumentException("Trip with id doesn't exist: " + tripId);
        }
        Trip trip = allTrips.get(tripId);
        trip.assignDriver(driver);
    }

    public void startTrip(String tripId) {
        if(!allTrips.containsKey(tripId)) {
            throw new IllegalArgumentException("Trip with id doesn't exist: " + tripId);
        }
        Trip trip = allTrips.get(tripId);
        trip.startTrip();
    }

    public Double completeTrip(String tripId) {
        if(!allTrips.containsKey(tripId)) {
            throw new IllegalArgumentException("Trip with id doesn't exist: " + tripId);
        }
        Trip trip = allTrips.get(tripId);
        return trip.completeTrip(pricingCalculator);
    }

    public void cancelTrip(String tripId) {
        if(!allTrips.containsKey(tripId)) {
            throw new IllegalArgumentException("Trip with id doesn't exist: " + tripId);
        }
        Trip trip = allTrips.get(tripId);
        trip.cancelTrip();
    }
    
}
