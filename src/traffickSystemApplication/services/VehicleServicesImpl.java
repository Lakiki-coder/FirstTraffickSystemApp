package traffickSystemApplication.services;

import org.springframework.stereotype.Component;
import traffickSystemApplication.data.repositories.*;
import traffickSystemApplication.data.model.*;
import traffickSystemApplication.dtos.requests.*;
import traffickSystemApplication.dtos.responses.VehicleResponse;
import traffickSystemApplication.dtos.responses.ViewTicketResponse;
import traffickSystemApplication.dtos.responses.ViewVehicleResponse;
import traffickSystemApplication.exceptions.officerException.OfficerExistException;
import traffickSystemApplication.exceptions.vehicleExceptions.VehicleExistException;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import traffickSystemApplication.utils.*;
//import org.springframework.stereotype.Repository;

import java.util.Optional;

import static traffickSystemApplication.utils.VehicleMapper.responseVehicle;

@Service
@Component
@NoArgsConstructor
public class VehicleServicesImpl implements VehicleService{
    @Autowired
    private VehicleRepository repository;


    @Override
    public VehicleResponse registerVehicle(VehicleRequest request) {
        Vehicle vehicle = VehicleMapper.toVehicle(request);
        Vehicle save = repository.save(vehicle);
        return responseVehicle(save);
    }

    @Override
    public ViewVehicleResponse viewVehicle(String id) {
        Optional<Vehicle> search = repository.findById(id);
        if (search.isEmpty()) {
            throw new VehicleExistException("Vehicle with id " + id + " does not exist");
        }

        ViewVehicleResponse response = new ViewVehicleResponse();
        response.setPaidDate(search.get().getPaidDate());
        response.setOfficerId(search.get().getOfficerId());
        response.setId(search.get().getId());
        return response;
    }
/*
public Ticket issueTicket(IssueTicketRequest request) {
    String officerId = request.getOfficerId();  // use it however you want
}

 */

    //@Override
    public void deleteAll() { repository.deleteAll(); }
}