package traffickSystemApplication.services;

import traffickSystemApplication.dtos.requests.VehicleRequest;
import traffickSystemApplication.dtos.responses.VehicleResponse;
import traffickSystemApplication.dtos.responses.ViewVehicleResponse;

public interface VehicleService {

    VehicleResponse registerVehicle(VehicleRequest request);
    ViewVehicleResponse viewVehicle(String id);
    void deleteAll();
}
