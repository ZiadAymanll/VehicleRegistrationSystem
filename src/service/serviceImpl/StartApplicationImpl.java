package service.serviceImpl;

import exception.DuplicatePlateException;
import exception.InvalidInputException;
import exception.VehicleNotFoundException;
import model.Car;
import model.Motorcycle;
import model.Truck;
import model.Vehicle;
import service.RegistrationService;
import service.StartApplication;
import util.impl.InputValidatorImpl;

import java.time.Year;
import java.util.List;
import java.util.Scanner;

public class StartApplicationImpl implements StartApplication {

    RegistrationServiceImpl registrationService = new RegistrationServiceImpl();
    InputValidatorImpl  inputValidator = new InputValidatorImpl();
    Scanner input = new Scanner(System.in);

    @Override
    public void start() {

        System.out.println("======================================== \n" +
                "VEHICLE REGISTRATION SYSTEM ");

        System.out.println("======================================== ");

        int count = 0;
        while(true){
            count++;
            System.out.println(
                    "1. Register New Vehicle                  \n" +
                    "2. Search Vehicle by Plate               \n" +
                    "3. Update Owner Name                     \n" +
                    "4. Delete Vehicle                        \n" +
                    "5. List All Vehicles                     \n" +
                    "6. Filter by Vehicle Type                \n" +
                    "7. Show Owner History                    \n" +
                    "8. Show Expired Registrations            \n" +
                    "9. Statistics Report                     \n" +
                    "0. Exit                                  \n" +
                    "======================================== \n" +
                    "Enter your choice:");

            int choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1:
                    registerVehicle();
                    break;
                case 2:
                    searchByPlate();
                    break;
                case 3 :
                    updateOwner();
                    break;
                case 4:
                    deleteVehicle();
                    break;
                case 5 :
                    listAllVehicles();
                    break;
                case 6 :
                    filterByType();
                    break;
                case 7 :
                    ownerHistory();
                    break;
                case 8 :
                    expiredRegistrations();
                    break;
                case 9 :
                    break;
                case 0:
                    count = 3 ;
                    break;
                default :
                    System.out.println("Invalid choice" +
                            "please try again");

            }
            if(count == 3) {
                System.out.println("byeeeee");
                break;
            }

        }
    }

    private void registerVehicle() {
        try{
        System.out.println("Please enter the plate number:");
        String plate = inputValidator.validatePlate(input.nextLine());
            System.out.print("Enter owner name: ");
            String owner = inputValidator.validateOwnerName(input.nextLine());

            System.out.print("Enter vehicle type (Car / Truck / Motorcycle): ");
            String type = inputValidator.validateVehicleType(input.nextLine());

            System.out.print("Enter registration year: ");
            int year = inputValidator.validateYear(input.nextLine());

            System.out.print("Enter status (ACTIVE / EXPIRED): ");
            String status = inputValidator.validateStatus(input.nextLine());

            Vehicle v = switch (type) {
                case "Car" -> {
                    System.out.print("Enter number of doors: ");
                    int doors = Integer.parseInt(input.nextLine().trim());
                    yield new Car(plate, owner, year, status, doors);
                }
                case "Truck" -> {
                    System.out.print("Enter cargo capacity (tons): ");
                    double cargo = Double.parseDouble(input.nextLine().trim());
                    yield new Truck(plate, owner, year, status, cargo);
                }
                default -> {  // Motorcycle
                    System.out.print("Enter engine type (Sport / Cruiser / Off-Road): ");
                    String engine = input.nextLine().trim();
                    yield new Motorcycle(plate, owner, year, status, engine);
                }
            };
            registrationService.registerVehicle(v);
            System.out.println("Vehicle registered successfully: " + v);

        }catch (DuplicatePlateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        }
    }

    private  void searchByPlate() {
        try {
            System.out.print("Enter plate number: ");
            String plate = input.nextLine().trim();
            Vehicle v = registrationService.findByPlate(plate);
            System.out.println("Found: " + v);
            System.out.println("Registration Label: " + v.getRegistrationLabel());

        } catch (VehicleNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private  void updateOwner() {
        try {
            System.out.print("Enter plate number: ");
            String plate = input.nextLine().trim();

            System.out.print("Enter new owner name: ");
            String newOwner = inputValidator.validateOwnerName(input.nextLine());

            registrationService.updateOwner(plate, newOwner);
            System.out.println("Updated: " + registrationService.findByPlate(plate));

        } catch (VehicleNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Input Error: " + e.getMessage());
        }
    }

    private  void deleteVehicle() {
        try {
            System.out.print("Enter plate number to delete: ");
            String plate = input.nextLine().trim();
            registrationService.deleteVehicle(plate);

        } catch (VehicleNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private  void listAllVehicles() {
        List<Vehicle> all = registrationService.getAllVehicles();
        if (all.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        System.out.println("\n──── All Registered Vehicles ────");
        all.forEach(v -> System.out.println(v));  // بيطبع كل سيارة باستخدام toString()
        System.out.println("Total: " + all.size() + " vehicles");
    }

    private  void filterByType() {
        try {
            System.out.print("Enter vehicle type (Car / Truck / Motorcycle): ");
            String type = inputValidator.validateVehicleType(input.nextLine());

            List<Vehicle> results = registrationService.filterByVehicleType(type);
            if (results.isEmpty()) {
                System.out.println("No " + type + "s found.");
                return;
            }

            System.out.println("\n──── " + type + "s ────");
            results.forEach(v -> System.out.println(v));
            System.out.println("Found: " + results.size());

        } catch (InvalidInputException e) {
            System.out.println("Input Error: " + e.getMessage());
        }
    }

    private  void ownerHistory() {
        System.out.print("Enter owner name (or part of it): ");
        String name = input.nextLine().trim();

        List<Vehicle> results = registrationService.getVehiclesByOwner(name);
        if (results.isEmpty()) {
            System.out.println("No vehicles found for owner: " + name);
            return;
        }

        System.out.println("\n──── Vehicles for owner containing '" + name + "' ────");
        results.forEach(v -> System.out.println(v));
        System.out.println("Found: " + results.size());
    }

    private void expiredRegistrations() {
        int currentYear = Year.now().getValue();
        List<Vehicle> expired = registrationService.getExpiredRegistrations(currentYear);

        if (expired.isEmpty()) {
            System.out.println("No expired registrations found.");
            return;
        }

        System.out.println("\n──── Expired Registrations (registered > 5 years ago) ────");
        expired.forEach(v -> System.out.println(v + " | Age: " +
                (currentYear - v.getRegistrationYear()) + " years"));
        System.out.println("Found: " + expired.size());
    }



}
