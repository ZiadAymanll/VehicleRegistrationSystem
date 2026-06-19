package model;

import java.util.*;

public class VehicleRegistration {

    private final String name = "Ziad VehicleRegistration";

    private List<Vehicle> vehicleList = new ArrayList<>();
    private Map<String, Vehicle> plateIndex = new HashMap<>();
    private Set<String> registeredPlates = new HashSet<>();

    public String getName() {
        return name;
    }

    public List<Vehicle> getVehicleList() {
        return vehicleList;
    }

    public Map<String, Vehicle> getPlateIndex() {
        return plateIndex;
    }

    public Set<String> getRegisteredPlates() {
        return registeredPlates;
    }
}
