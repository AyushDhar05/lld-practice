package trip;

public class Main {
    public static void main (String[] args) {
        // System.out.println("hello world");
        PricingCalculator pricingCalculator = new FlatPricing();
        TripService tripService = new TripService(pricingCalculator);

        try {
            Trip trip1 = tripService.requestTrip(new Rider("1", "R1"),
                                                new Location("London"), 
                                                new Location("Tokyo"));
            System.out.println("State of trip1" + " is " + trip1.getState());

            tripService.assignDriver(trip1.getId(), new Driver("D1", "dr1"));
            System.out.println("State of trip1" + " is " + trip1.getState());

            tripService.startTrip(trip1.getId());
            System.out.println("State of trip1" + " is " + trip1.getState());

            double fair1 = tripService.completeTrip(trip1.getId());
            System.out.println("State of trip1" + " is " + trip1.getState());
            
            System.out.println("Fair for Trip1 is: " + fair1);
        } catch (Exception e) {
            System.out.println("Something went wrong in trip1" + e.getMessage());
        }

        System.out.println("=========================");

        try {
            Trip trip2 = tripService.requestTrip(new Rider("1", "R1"),
                                                new Location("London"), 
                                                new Location("Tokyo"));
            System.out.println("State of trip2" + " is " + trip2.getState());

            tripService.assignDriver(trip2.getId(), null);
            System.out.println("State of trip2" + " is " + trip2.getState());

        } catch (IllegalStateException es) {
            System.out.println(es.getMessage());
        } catch (IllegalArgumentException ea) {
            System.out.println(ea.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        System.out.println("=========================");

        try {
            Trip trip3 = tripService.requestTrip(new Rider("1", "R1"),
                                                new Location("London"), 
                                                new Location("Tokyo"));
            System.out.println("State of trip3" + " is " + trip3.getState());

            tripService.assignDriver(trip3.getId(), new Driver("D1", "dr1"));
            System.out.println("State of trip3" + " is " + trip3.getState());

            tripService.startTrip(trip3.getId());
            System.out.println("State of trip3" + " is " + trip3.getState());

            tripService.cancelTrip(trip3.getId());
            System.out.println("State of trip3" + " is " + trip3.getState());

        } catch (IllegalStateException es) {
            System.out.println(es.getMessage());
        } catch (IllegalArgumentException ea) {
            System.out.println(ea.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=========================");

        try {
            Trip trip4 = tripService.requestTrip(new Rider("1", "R1"),
                                                new Location("London"), 
                                                new Location("Tokyo"));
            System.out.println("State of trip4" + " is " + trip4.getState());

            tripService.assignDriver(trip4.getId(), new Driver("D1", "dr1"));
            System.out.println("State of trip4" + " is " + trip4.getState());

            tripService.cancelTrip(trip4.getId());
            System.out.println("State of trip4" + " is " + trip4.getState());

            tripService.cancelTrip(trip4.getId());
            System.out.println("State of trip4" + " is " + trip4.getState());

        } catch (IllegalStateException es) {
            System.out.println(es.getMessage());
        } catch (IllegalArgumentException ea) {
            System.out.println(ea.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=========================");

        TripService surgeTripService = new TripService(new SurgePricing(1.5d));

        try {
            Trip trip_s = surgeTripService.requestTrip(new Rider("1", "R1"),
                                                new Location("London"), 
                                                new Location("Tokyo"));
            System.out.println("State of trip_s" + " is " + trip_s.getState());

            surgeTripService.assignDriver(trip_s.getId(), new Driver("D1", "dr1"));
            System.out.println("State of trip_s" + " is " + trip_s.getState());

            surgeTripService.startTrip(trip_s.getId());
            System.out.println("State of trip_s" + " is " + trip_s.getState());

            double fare = surgeTripService.completeTrip(trip_s.getId());
            System.out.println("State of trip_s" + " is " + trip_s.getState());
            
            System.out.println("Fair for trip_s is: " + fare);
        } catch (Exception e) {
            System.out.println("Something went wrong in trip_s" + e.getMessage());
        }


        System.out.println("=========================");

        try {
            Trip trip5 = tripService.requestTrip(new Rider("1", "R1"),
                                                new Location("London"), 
                                                new Location("Tokyo"));
            System.out.println("State of trip5" + " is " + trip5.getState());

            tripService.assignDriver(trip5.getId(), null);
            System.out.println("State of trip5" + " is " + trip5.getState());

            tripService.cancelTrip(trip5.getId());
            System.out.println("State of trip5" + " is " + trip5.getState());

            tripService.cancelTrip(trip5.getId());
            System.out.println("State of trip5" + " is " + trip5.getState());

        } catch (IllegalStateException es) {
            System.out.println(es.getMessage());
        } catch (IllegalArgumentException ea) {
            System.out.println(ea.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
