package util.impl;

import exception.InvalidInputException;
import util.InputValidator;

import java.time.Year;


public class InputValidatorImpl implements InputValidator {

    @Override
    public String validatePlate(String plate) {
        if(plate == null || plate.isEmpty()){
            throw new InvalidInputException("Plate is empty");
        }
        String upperCasePlate = plate.toUpperCase();
        if(!upperCasePlate.matches("[A-Z0-9-]{3,10}"))
            throw new InvalidInputException(
                    "Plate number must be 3-10 alphanumeric characters (e.g. ABC-001)");

        return upperCasePlate;

    }

    @Override
    public String validateOwnerName(String name) {
        if (name == null || name.isBlank())
            throw new InvalidInputException("Owner name cannot be empty");

        String trimmed = name.trim();

        if (trimmed.length() < 3)
            throw new InvalidInputException("Owner name must be at least 3 characters");

        // بنسمح بحروف وـ spaces وـ hyphens (زي "Ahmed Ali" أو "Ali-Hassan")
        if (!trimmed.matches("[a-zA-Z \\-]+"))
            throw new InvalidInputException("Owner name must contain only letters");

        return trimmed;

    }

    @Override
    public String validateVehicleType(String type) {
        if (type == null || type.isBlank())
            throw new InvalidInputException("Vehicle type cannot be empty");

        String trimmed = type.trim();

        // equalsIgnoreCase عشان "car" و "Car" و "CAR" كلها تنفع
        if (!trimmed.equalsIgnoreCase("Car") &&
                !trimmed.equalsIgnoreCase("Truck") &&
                !trimmed.equalsIgnoreCase("Motorcycle")) {
            throw new InvalidInputException(
                    "Invalid type. Use: Car, Truck, Motorcycle");
        }
        return trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1).toLowerCase();
    }

    public  int validateYear(String yearStr) {
        int currentYear = Year.now().getValue();  // السنة الحالية

        int year;
        try {
            year = Integer.parseInt(yearStr.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Year must be a valid number");
        }

        if (year < 1990 || year > currentYear)
            throw new InvalidInputException(
                    "Year must be between 1990 and " + currentYear);

        return year;
    }

    // ── Validate Status ──
    // بس ACTIVE أو EXPIRED
    public  String validateStatus(String status) {
        if (status == null || status.isBlank())
            throw new InvalidInputException("Status cannot be empty");

        String upper = status.trim().toUpperCase();

        if (!upper.equals("ACTIVE") && !upper.equals("EXPIRED"))
            throw new InvalidInputException("Status must be ACTIVE or EXPIRED");

        return upper;
    }
}