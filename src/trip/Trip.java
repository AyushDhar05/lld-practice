package trip;

import java.util.EnumSet;

public class Trip {
    private String id;
    private Rider rider;
    private Location pickup;
    private Location dropOff;
    private TripState state;
    private Double fair;
    private Driver driver;

    public Trip(String id, Rider rider, Location pickup, Location dropOff) {
        this.id = id;
        this.rider = rider;
        this.pickup = pickup;
        this.dropOff = dropOff;
        this.state = TripState.REQUESTED;
        this.fair = 0.0d;
    }

    public void assignDriver(Driver driver) {
        if (state != TripState.REQUESTED) {
            throw new IllegalStateException("Cannot cancel trip in current state: " + state);
        }
        this.driver = driver;
    }

    public void startTrip() {
        if (state != TripState.DRIVER_ASSIGNED) {
            throw new IllegalStateException("Cannot cancel trip in current state: " + state);
        }
        this.state = TripState.IN_PROGRESS;
    }

    public Double completeTrip (PricingCalculator pricingCalculator) {
        if (state != TripState.IN_PROGRESS) {
            throw new IllegalStateException("Cannot cancel trip in current state: " + state);
        }
        this.state = TripState.COMPLETED;
        this.fair = pricingCalculator.calculateFair(this);
        return this.getFair();
    }   

    public void cancelTrip() {
        if(!EnumSet.of(TripState.REQUESTED, TripState.DRIVER_ASSIGNED).contains(state)) {
            throw new IllegalStateException("Cannot cancel trip in current state: " + state);
        }
        this.state = TripState.CANCELLED;
    }

    public String getId() {
        return id;
    }

    public Double getFair() {
        return fair;
    }

    public TripState getState() {
        return state;
    }

    
}
