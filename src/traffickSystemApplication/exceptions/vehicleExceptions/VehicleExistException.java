package traffickSystemApplication.exceptions.vehicleExceptions;

import traffickSystemApplication.exceptions.officerException.OfficerExistException;

public class VehicleExistException extends OfficerExistException {
    public VehicleExistException(String message) {
        super(message);
    }
}
