package model;

public class Truck extends Vehicle {

    private final double cargoCapacityTons;

    public Truck(String platNumber, String ownerName, int registrationYear, String status , double cargoCapacityTons) {
        super(platNumber,ownerName,"Truck",registrationYear,status);
        this.cargoCapacityTons = cargoCapacityTons;
    }

    public double getCargoCapacityTons() {
        return cargoCapacityTons;
    }



    @Override
    public String getRegistrationLabel() {
        return "Commercial Truck — Cargo: "+ cargoCapacityTons +" tons";
    }

    @Override
    public String toString(){
        return super.toString()  + "  |  cargoCapacityTons : "+cargoCapacityTons;
    }
}
