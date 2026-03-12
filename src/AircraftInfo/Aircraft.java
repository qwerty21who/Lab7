package AircraftInfo;

import java.util.ArrayList;
import java.util.List;

public class Aircraft {
    private String name;
    private String modal;   // UML says modal
    private int manufacturingYear;
    private List<Flight> flights;

    public Aircraft() {
        this.flights = new ArrayList<>();
    }

    public Aircraft(String name, String modal, int manufacturingYear) {
        this.name = name;
        this.modal = modal;
        this.manufacturingYear = manufacturingYear;
        this.flights = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModal() {
        return modal;
    }

    public void setModal(String modal) {
        this.modal = modal;
    }

    public int getManufacturingYear() {
        return manufacturingYear;
    }

    public void setManufacturingYear(int manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }
}
