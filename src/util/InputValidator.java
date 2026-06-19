package util;

public interface InputValidator {
    String validatePlate(String plate);
    String validateOwnerName(String name);
    String validateVehicleType(String type);
    int validateYear(String yearStr);
    String validateStatus(String status);
}
