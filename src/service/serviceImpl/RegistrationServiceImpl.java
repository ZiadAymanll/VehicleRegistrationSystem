package service.serviceImpl;

import exception.DuplicatePlateException;
import exception.VehicleNotFoundException;
import model.Vehicle;
import model.VehicleRegistration;
import service.RegistrationService;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class RegistrationServiceImpl implements RegistrationService {


    VehicleRegistration vehicleRegistration = new VehicleRegistration();


    @Override
    public boolean registerVehicle(Vehicle vehicle) {
        if(vehicleRegistration.getRegisteredPlates().add(vehicle.getPlatNumber().toUpperCase())){
            vehicleRegistration.getPlateIndex().put(vehicle.getPlatNumber().toUpperCase(), vehicle);
            vehicleRegistration.getVehicleList().add(vehicle);
            return true;
        }
        else{
            throw new DuplicatePlateException("Duplicate plate number");
        }
    }

    @Override
    public boolean deleteVehicle(String platNumber) {
        Vehicle vehicle = findByPlate(platNumber);
        if(vehicle != null){
            vehicleRegistration.getVehicleList().remove(vehicle);
            vehicleRegistration.getPlateIndex().remove(platNumber.toUpperCase());
            vehicleRegistration.getRegisteredPlates().remove(platNumber.toUpperCase());
            System.out.println("Vehicle " + platNumber.toUpperCase() + " deleted successfully.");
            return  true;
        }
        else{
            throw new VehicleNotFoundException("Vehicle " + platNumber.toUpperCase() + " not found.");
        }

    }

    @Override
    public Vehicle findByPlate(String platNumber) {
        String plat = platNumber.toUpperCase();
        if(vehicleRegistration.getPlateIndex().containsKey(plat)){
            return vehicleRegistration.getPlateIndex().get(plat);
        }
        else{
            throw new VehicleNotFoundException("Vehicle " + platNumber.toUpperCase() + " not found.");
        }
    }

    @Override
    public boolean updateOwner(String plate, String newOwner) {
        Vehicle vehicle = findByPlate(plate);



        if(vehicle != null){
            vehicle.setOwnerName(newOwner);
            return true;
        }
        else{
            throw new VehicleNotFoundException("Vehicle " + plate.toUpperCase() + " not found.");
        }
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRegistration.getVehicleList();
    }

    @Override
    public List<Vehicle> filterByVehicleType(String type) {
        return  vehicleRegistration.getVehicleList().stream()
                .filter(vehicle -> vehicle.getVehicleType()
                        .equals(type)).collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> getVehiclesByOwner(String plate) {
        return vehicleRegistration.getVehicleList().stream()
                .filter(v -> v.getOwnerName().toLowerCase()
                        .contains(v.getOwnerName().toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> getExpiredRegistrations(int currentYear) {
        return vehicleRegistration.getVehicleList().stream()
                .filter(vehicle -> currentYear - vehicle.getRegistrationYear() > 5)
                .sorted(Comparator.comparingInt(Vehicle::getRegistrationYear))
                .collect(Collectors.toList());
    }
}
