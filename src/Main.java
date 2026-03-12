import AircraftInfo.*;
import AllUsers.Customer;
import AllUsers.Passenger;
import AllUsers.SystemService;
import Enums.*;
import PaymentInfo.CreditCardTransaction;
import PaymentInfo.Payment;

import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== AIRLINE MANAGEMENT SYSTEM TEST =====");

        // 1. Basic setup
        Address address = new Address("Street 1", "Tashkent", "UZ", "100000", "Uzbekistan");

        Airport tashkent = new Airport("Tashkent Airport", address, "TAS");
        Airport dubai = new Airport("Dubai Airport", address, "DXB");

        Airline airline = new Airline("Uzbek Airways", "HY");

        Flight flight = new Flight();
        flight.setFlightNumber("HY101");
        flight.setDeparture(tashkent);
        flight.setArrival(dubai);
        flight.setDurationInMinutes(180);

        FlightInstance instance = new FlightInstance();
        instance.setDepartureTime(new Date());
        instance.setGate("A1");
        instance.setStatus(FlightStatus.SCHEDULED);

        flight.getInstances().add(instance);
        airline.addFlight(flight);

        Customer customer = new Customer("Abbos", address, "abbos@mail.com", "123456", "FF001");
        Passenger passenger = new Passenger();
        SystemService system = new SystemService();

        // 2. Search flight
        List<Flight> foundFlights = airline.searchFlights(tashkent, dubai);
        System.out.println("Flights found: " + foundFlights.size());

        // 3. Create itinerary
        Itinerary itinerary = new Itinerary();
        boolean itineraryCreated = customer.createItinerary(itinerary);
        System.out.println("Create itinerary: " + itineraryCreated);

        // 4. Create reservation and connect it to a flight instance
        FlightReservation reservation = new FlightReservation();
        reservation.setReservationNumber("R001");
        reservation.setFlight(instance);

        boolean reservationCreated = itinerary.makeReservation(reservation);
        System.out.println("Create reservation: " + reservationCreated);

        // 5. Add passenger
        boolean passengerAdded = reservation.addPassenger(passenger);
        System.out.println("Add passenger: " + passengerAdded);

        // 6. Assign seat
        FlightSeat seat = new FlightSeat("12A", SeatType.REGULAR, SeatClass.ECONOMY);
        seat.setFare(300.0);

        boolean seatAssigned = reservation.assignSeatToPassenger(passenger, seat);
        System.out.println("Assign seat: " + seatAssigned);

        // 7. Make payment
        Payment payment = new CreditCardTransaction(1, seat.getFare(), PaymentStatus.PENDING, "Abbos");
        boolean paymentDone = itinerary.makePayment(payment);
        System.out.println("Make payment: " + paymentDone);
        System.out.println("Payment status: " + payment.getStatus());

        // 8. Confirm reservation
        boolean reservationConfirmed = reservation.confirmReservation();
        System.out.println("Confirm reservation: " + reservationConfirmed);
        System.out.println("Reservation status: " + reservation.getStatus());

        // 9. Send itinerary notification
        boolean notificationSent = system.sendItineraryNotification(itinerary);
        System.out.println("Send itinerary notification: " + notificationSent);

        // 10. Cancel itinerary -> cancel reservation -> refund payment
        boolean itineraryCanceled = customer.cancelItinerary(itinerary);
        System.out.println("Cancel itinerary: " + itineraryCanceled);
        System.out.println("Payment status after cancel: " + payment.getStatus());
        System.out.println("Reservation status after cancel: " + reservation.getStatus());

        System.out.println("===== TEST FINISHED =====");
    }
}