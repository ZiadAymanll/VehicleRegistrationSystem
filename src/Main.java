import model.Car;
import model.Motorcycle;
import model.Truck;
import model.Vehicle;
import service.RegistrationService;
import service.StartApplication;
import service.serviceImpl.RegistrationServiceImpl;
import service.serviceImpl.StartApplicationImpl;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new Car("ABC-001", "Sara Ahmed", 2022, "ACTIVE", 4);
        Vehicle v2 = new Truck("TRK-099", "Ali Hassan", 2020, "ACTIVE", 8.5);
        Vehicle v3 = new Motorcycle("MOT-555", "Omar Said", 2023, "ACTIVE", "Sport");

        Vehicle a = new Car("abc-001", "Ali", 2021, "ACTIVE", 4);
        Vehicle b = new Car("ABC-001", "Sara", 2022, "ACTIVE", 2);

        RegistrationService registrationService = new RegistrationServiceImpl();
        registrationService.registerVehicle(v1);
        registrationService.registerVehicle(v2);
        registrationService.registerVehicle(v3);
//        registrationService.registerVehicle(a);5
//        registrationService.registerVehicle(b);
        StartApplication startApplication = new StartApplicationImpl();
        startApplication.start();

    }
}