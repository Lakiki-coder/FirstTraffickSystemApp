package traffickSystemApplication.utils;

import traffickSystemApplication.data.model.Ticket;
import traffickSystemApplication.dtos.requests.IssueTicketRequest;
import traffickSystemApplication.dtos.responses.IssueTicketResponse;


public class TicketMapper {
    public static Ticket toTicket(IssueTicketRequest request) {
        Ticket ticket = new Ticket();
        ticket.setOffence(String.valueOf(request.getOffence()));
        ticket.setOfficerId(request.getOfficerId());
        ticket.setVehicleId(request.getVehicleId());
        ticket.setVehicleName(request.getVehicleName());
        ticket.setHaspaid(request.getHaspaid());
        ticket.setIssuer(request.getIssuer());
        ticket.setDateOfBooking(request.getDateOfBooking());
        ticket.setDateOfPayment(request.getDateOfPayment());

        return ticket;
    }



    public static IssueTicketResponse response(Ticket ticket){

        IssueTicketResponse response = new IssueTicketResponse();
        response.setOffence(ticket.getOffence());
        response.setVehicleId(String.valueOf(ticket.getVehicleId()));
        response.setVehicleName(ticket.getVehicleName());
        response.setHaspaid(ticket.getHaspaid());
        response.setIssuer(ticket.getIssuer());
        response.setDateOfBooking(ticket.getDateOfBooking());
        response.setTicketId(ticket.getTicketId());
        response.setDateOfPayment(ticket.getDateOfPayment());

        return response;
    }

}
