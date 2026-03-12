package AircraftInfo;

import AircraftInfo.Airport;
import AircraftInfo.FlightReservation;
import PaymentInfo.Payment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Itinerary {

    private Airport startingAirport;
    private Airport finalAirport;
    private Date creationDate;
    private List<FlightReservation> reservations = new ArrayList<>();

    public List<FlightReservation> getReservations() {
        return reservations;
    }

    public boolean makeReservation(FlightReservation reservation) {
        if (reservation == null) {
            return false;
        }
        return reservations.add(reservation);
    }

    public boolean mkePayment(Payment payment) {
        if (payment == null) {
            return false;
        }
        return payment.makeTransaction();
    }
    public boolean cancelItinerary() {
        if (reservations == null || reservations.isEmpty()) {
            return false;
        }

        for (FlightReservation reservation : reservations) {
            reservation.cancelReservation();
        }

        return true;
    }
}