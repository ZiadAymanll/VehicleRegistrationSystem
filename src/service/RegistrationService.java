package service;

import model.Vehicle;

import java.util.List;

public interface RegistrationService {
    public boolean  registerVehicle(Vehicle vehicle);
    public boolean deleteVehicle(String platNumber);
    public Vehicle findByPlate(String platNumber);
    public boolean updateOwner(String plate, String newOwner);
    public List<Vehicle> getAllVehicles();
    public List<Vehicle> filterByVehicleType(String type);
    public List<Vehicle> getVehiclesByOwner(String plate);
    public List<Vehicle> getExpiredRegistrations(int currentYear);




//     List All Vehicles
//6. Filter by Vehicle Type
//7. Show Owner History
//8. Show Expired Registrations
//9. Statistics Report
}
