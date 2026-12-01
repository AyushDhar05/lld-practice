package trip;

import java.util.EnumSet;

public class Trip {
    private final String id;
    private final Rider rider;
    private final Location pickup;
    private final Location dropOff;
    private TripState state;
    private double fare;
    private Driver driver;

    public Trip(String id, Rider rider, Location pickup, Location dropOff) {
        this.id = id;
        this.rider = rider;
        this.pickup = pickup;
        this.dropOff = dropOff;
        this.state = TripState.REQUESTED;
        this.fare = 0.0d;
    }

    public void assignDriver(Driver driver) {
        if (driver == null) throw new IllegalArgumentException("Driver Can't be blank. Couldn't assign to trip with id: " + this.getId());
        if (state != TripState.REQUESTED) {
            throw new IllegalStateException("Cannot assign driver to trip id: " + this.getId() + ". Current state: " + state);
        }
        this.driver = driver; 
        this.state = TripState.DRIVER_ASSIGNED;
    }

    public void startTrip() {
        if (state != TripState.DRIVER_ASSIGNED) {
            throw new IllegalStateException("Cannot start trip with id: " + this.getId() + ". Current state: " + state);
        }
        this.state = TripState.IN_PROGRESS;
    }

    public double completeTrip (PricingCalculator pricingCalculator) {
        if (state != TripState.IN_PROGRESS) {
            throw new IllegalStateException("Cannot complete trip with id: " + this.getId() + ". Current state: " + state);
        }
        this.fare = pricingCalculator.calculateFare(this);
        this.state = TripState.COMPLETED;
        return this.getFare();
    }   

    public void cancelTrip() {
        if(!EnumSet.of(TripState.REQUESTED, TripState.DRIVER_ASSIGNED).contains(state)) {
            throw new IllegalStateException("Cannot cancel trip with id: " + this.getId() + ". Current state: " + state);
        }
        this.state = TripState.CANCELLED;
    }

    public String getId() {
        return id;
    }

    public double getFare() {
        return fare;
    }

    public TripState getState() {
        return state;
    }

    
}
