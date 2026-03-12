package AircraftInfo;

import AllUsers.Passenger;
import Enums.ReservationStatus;
import Notification.EmailNotification;
import Notification.Notification;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlightReservation {

    private String reservationNumber;
    private FlightInstance flight;
    private Map<Passenger, FlightSeat> seatMap = new HashMap<>();
    private ReservationStatus status;

    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }

    public boolean addPassenger(Passenger passenger) {
        if (passenger == null || seatMap.containsKey(passenger)) {
            return false;
        }
        seatMap.put(passenger, null);
        return true;
    }

    public boolean assignSeatToPassenger(Passenger passenger, FlightSeat seat) {
        if (passenger == null || seat == null) {
            return false;
        }

        if (!seatMap.containsKey(passenger)) {
            return false;
        }

        seatMap.put(passenger, seat);
        return true;
    }

    public boolean updateReservationStatus(ReservationStatus newStatus) {
        if (newStatus == null) {
            return false;
        }
        status = newStatus;
        return true;
    }

    public boolean cancelReservation() {
        status = ReservationStatus.CANCELLED;
        sendCancelNotification();
        return true;
    }

    private void sendCancelNotification() {
        Notification notification = new EmailNotification();
        notification.send();
    }
}