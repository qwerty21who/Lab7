package AircraftInfo;

import Enums.FlightStatus;

import java.sql.Time;

public class FlightInstance {
    private Time departureTime;
    private String gate;
    private FlightStatus status;

    public FlightInstance(Time departureTime, String gate, FlightStatus status) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.status = status;
    }

    public FlightInstance() {

    }

    public Time getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Time departureTime) {
        this.departureTime = departureTime;
    }

    public String getGate() {
        return gate;
    }

    public void setGate(String gate) {
        this.gate = gate;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public boolean cancel() {
        this.status = FlightStatus.CANCELLED;
        return true;
    }

    public void updateStatus() {
    }
}
