package exception;

public class VehicleNotFoundException extends RuntimeException {

    public VehicleNotFoundException(String plateNumber) {
        super(" the user sees No vehicle found with plate: " + plateNumber);
    }
}
