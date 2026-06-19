package model;

import java.util.Locale;
import java.util.Objects;

public abstract class Vehicle {


    private final String platNumber;
    private String ownerName;
    private final String vehicleType;
    private final int registrationYear;
    private String status;

    Vehicle(String platNumber, String ownerName, String vehicleType, int registrationYear, String status) {
        this.platNumber = platNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationYear = registrationYear;
        this.status = status;

    }

    public String getPlatNumber() {
        return platNumber;
    }


    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getRegistrationYear() {
        return registrationYear;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "["+platNumber + "]  | " + vehicleType + "  |  Owner : " + ownerName
                + "  |  year : " + registrationYear + "  |  status : " + status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return platNumber.equalsIgnoreCase(vehicle.platNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(platNumber.toLowerCase());
    }

    public abstract String getRegistrationLabel();
}
