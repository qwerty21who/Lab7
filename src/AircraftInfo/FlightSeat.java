package AircraftInfo;

import Enums.SeatClass;
import Enums.SeatType;

public class FlightSeat extends Seat {
    private float fare;
    private String reservationNumber;


    public FlightSeat(String seatNumber, SeatType type, SeatClass seatClass) {
        super(seatNumber, type, seatClass);
    }


}
