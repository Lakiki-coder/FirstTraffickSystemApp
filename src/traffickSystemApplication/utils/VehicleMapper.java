package traffickSystemApplication.utils;

import traffickSystemApplication.data.model.Vehicle;
import traffickSystemApplication.dtos.requests.VehicleRequest;
import traffickSystemApplication.dtos.responses.VehicleResponse;

public class VehicleMapper {
    public static Vehicle toVehicle(VehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setName(request.getName());
        vehicle.setModel(request.getModel());
        vehicle.setColour(request.getColour());
        vehicle.setChaiseNumber(request.getChaiseNumber());
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setYear(request.getYear());
        vehicle.setTickets(request.getTickets());
        return vehicle;
    }

    public static VehicleResponse responseVehicle(Vehicle vehicle){

        VehicleResponse response = new VehicleResponse();
        response.setName(vehicle.getName());
        response.setModel(vehicle.getModel());
        response.setColour(vehicle.getColour());
        response.setChaiseNumber(vehicle.getChaiseNumber().toString());
        response.setId(vehicle.getId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setTickets(vehicle.getTickets());
        response.setYear(vehicle.getYear());
        return response;
    }
}
