package traffickSystemApplication.services;
import org.springframework.data.mongodb.core.mapping.DBRef;
import traffickSystemApplication.data.model.Officer;
import traffickSystemApplication.data.model.Ticket;
import traffickSystemApplication.data.model.Vehicle;
import traffickSystemApplication.data.repositories.*;
import traffickSystemApplication.dtos.requests.IssueTicketRequest;

import traffickSystemApplication.dtos.responses.IssueTicketResponse;
import traffickSystemApplication.dtos.responses.SettleTicketResponse;
import traffickSystemApplication.dtos.responses.ViewTicketResponse;
import traffickSystemApplication.exceptions.officerException.OfficerExistException;
import traffickSystemApplication.exceptions.vehicleExceptions.VehicleExistException;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import traffickSystemApplication.utils.TicketMapper;

import java.time.LocalDateTime;
import java.util.Optional;

@NoArgsConstructor
@AllArgsConstructor
@Service
public class TicketServicesImpl implements TicketService {
    @Autowired
    private TicketRepository ticketRepo;
    private VehicleRepository vehicleRepo;
    private OfficerRepository officerRepo;







    public IssueTicketResponse issue(IssueTicketRequest request) {

            Ticket ticket = new Ticket();
            //ticket.setTicketId(request.getTicketId());
            ticket.setVehicleId(request.getVehicleId());
            ticket.setOfficerId(request.getOfficerId());
            ticket.setOffence(request.getOffence());
            ticket.setVehicleName(request.getVehicleName());
            ticket.setIssuer(request.getIssuer());
            ticket.setDateOfPayment(request.getDateOfPayment());
            ticket.setDateOfBooking(request.getDateOfBooking());


            ticketRepo.save(ticket);

        Optional<Vehicle> search = vehicleRepo.findById(request.getVehicleId());
        if (!search.isPresent()) throw new VehicleExistException("Vehicle with" + request.getVehicleId() + "does not exist");
        Vehicle vehicle = search.get();
        vehicle.getTickets().add(ticket);
        Vehicle saved = vehicleRepo.save(vehicle);

        IssueTicketResponse response = new IssueTicketResponse();
        response.setTicketId(ticket.getTicketId());
       // response.setOfficerId(ticket.getOfficerId());
        response.setOffence(ticket.getOffence());
        response.setVehicleName(ticket.getVehicleName());
        response.setIssuer(ticket.getIssuer());
        response.setDateOfPayment(ticket.getDateOfPayment());
        response.setDateOfBooking(ticket.getDateOfBooking());

        return response;
    }


    @Override
    public ViewTicketResponse viewTicket(String id) {
        Optional<Ticket> search = ticketRepo.findById(id);
        if (!search.isPresent()) {
            throw new OfficerExistException("Officer with id " + id + " does not exist");
        }

        ViewTicketResponse viewTicketResponse = new ViewTicketResponse();
        viewTicketResponse.setOffence(search.get().getOffence());
        viewTicketResponse.setVehicleId(search.get().getVehicleId());
        viewTicketResponse.setOfficerId(search.get().getOfficerId());



        return viewTicketResponse;
    }
    @Override
    public SettleTicketResponse settle(String id) {
        Optional<Ticket> ticket = ticketRepo.findById(id);

        Optional<Vehicle> search = vehicleRepo.findById(id);
        if (!search.isPresent()) throw new VehicleExistException("Vehicle with id " + id + " does not exist");

        if (!ticket.isPresent()) throw new OfficerExistException("Officer missing");

        ticket.get().getHaspaid();
        SettleTicketResponse settleTicketResponse = new SettleTicketResponse();

        settleTicketResponse.setTicket(ticket.get().getTicketId());
        settleTicketResponse.setDateOfPaymant(ticket.get().getDateOfPayment());
        settleTicketResponse.setHaspaid(true);

    return settleTicketResponse;


}

    public void deleteAll() { ticketRepo.deleteAll(); }
}
