import AircraftInfo.*;
import AllUsers.Customer;
import AllUsers.Passenger;
import AllUsers.SystemService;
import Enums.*;
import PaymentInfo.CreditCardTransaction;
import PaymentInfo.Payment;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== AIRLINE SYSTEM TEST START =====");

        // Address
        Address address = new Address("Street 1","Tashkent","UZ","100000","Uzbekistan");
        System.out.println("Address created.");

        // Airports
        Airport tashkent = new Airport("Tashkent Airport", address, "TAS");
        Airport dubai = new Airport("Dubai Airport", address, "DXB");
        System.out.println("Airports created.");

        // Flight
        Flight flight = new Flight();
        flight.setFlightNumber("HY101");
        flight.setDeparture(tashkent);
        flight.setArrival(dubai);
        flight.setDurationInMinutes(180);
        System.out.println("Flight created.");

        // Flight instance
        FlightInstance instance = new FlightInstance();
        instance.setGate("A1");
        instance.setStatus(FlightStatus.SCHEDULED);
        System.out.println("Flight instance created.");

        // Customer
        Customer customer = new Customer("Abbos", address, "abbos@mail.com", "123456", "FF001");
        System.out.println("Customer created.");

        // Itinerary
        Itinerary itinerary = new Itinerary();
        boolean itineraryCreated = customer.createItinerary(itinerary);
        System.out.println("Create itinerary: " + itineraryCreated);

        // Reservation
        FlightReservation reservation = new FlightReservation();
        boolean reservationMade = itinerary.makeReservation(reservation);
        System.out.println("Create reservation: " + reservationMade);

        // Passenger
        Passenger passenger = new Passenger();
        boolean passengerAdded = reservation.addPassenger(passenger);
        System.out.println("Add passenger: " + passengerAdded);

        // Seat
        FlightSeat seat = new FlightSeat("12A", SeatType.REGULAR, SeatClass.ECONOMY);
        boolean seatAssigned = reservation.assignSeatToPassenger(passenger, seat);
        System.out.println("Assign seat: " + seatAssigned);

        // Payment
        Payment payment = new CreditCardTransaction(1, 300.0, PaymentStatus.PENDING, "Abbos");
        boolean paymentDone = itinerary.mkePayment(payment);
        System.out.println("Make payment: " + paymentDone);

        // Notification
        SystemService system = new SystemService();
        boolean notificationSent = system.sendItineraryNotification(itinerary);
        System.out.println("Send notification: " + notificationSent);

        // Cancel itinerary
        boolean canceled = customer.cancelItinerary(itinerary);
        System.out.println("Cancel itinerary: " + canceled);

        System.out.println("===== AIRLINE SYSTEM TEST FINISHED =====");
    }
}