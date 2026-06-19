package model;

public class Car extends Vehicle {


    private final int  numberOfDoors ;

   public Car(String platNumber, String ownerName, int registrationYear, String status , int numberOfDoors) {
       super(platNumber,ownerName,"Car",registrationYear,status);
       this.numberOfDoors = numberOfDoors;
   }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }



    @Override
    public String getRegistrationLabel() {
        return "Passenger Car — Doors: "+numberOfDoors;
    }

    @Override
    public String toString() {
       return super.toString() + "  |   numberOfDoors : "+numberOfDoors;
    }
}
