package traffickSystemApplication.services;

import traffickSystemApplication.data.model.Ticket;
import traffickSystemApplication.dtos.requests.IssueTicketRequest;
import traffickSystemApplication.dtos.responses.IssueTicketResponse;
import traffickSystemApplication.dtos.responses.SettleTicketResponse;
import traffickSystemApplication.dtos.responses.ViewAllTicketResponse;
import traffickSystemApplication.dtos.responses.ViewTicketResponse;

public interface TicketService {
    IssueTicketResponse issue(IssueTicketRequest request);
    //ViewAllTicketResponse findById(String id);
    void deleteAll();
    SettleTicketResponse settle(String id);
    ViewTicketResponse viewTicket(String id);
}
