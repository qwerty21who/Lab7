import Enums.Adress;

import java.util.List;
import java.util.ArrayList;

public class Airport {

    private String name;
    private Adress address;
    private String code;

    // association: Airport ↔ Flight
    private List<Flight> flights;

    public Airport(String name, Adress address, String code) {
        this.name = name;
        this.address = address;
        this.code = code;
        this.flights = new ArrayList<>();
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public String getName() {
        return name;
    }

    public Adress getAddress() {
        return address;
    }

    public String getCode() {
        return code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(Adress address) {
        this.address = address;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }
}

