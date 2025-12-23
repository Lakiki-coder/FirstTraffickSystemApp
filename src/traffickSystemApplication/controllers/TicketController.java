package traffickSystemApplication.controllers;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;
import traffickSystemApplication.data.model.Ticket;
import traffickSystemApplication.dtos.requests.IssueTicketRequest;
import org.springframework.beans.factory.annotation.Autowired;
import traffickSystemApplication.dtos.responses.*;
import traffickSystemApplication.services.TicketService;

import java.util.Optional;

@RestController
//@AllArgsConstructor
//@NoArgsConstructor
@RequestMapping("/tickets")
public class TicketController {
    //@Autowired
    private static TicketService ticketServices;

    public TicketController(TicketService ticketServices) {
        this.ticketServices = ticketServices;
    }

    @PostMapping("/issue")
    public IssueTicketResponse issue(@RequestBody IssueTicketRequest request){
        return ticketServices.issue(request);
    }

    @GetMapping("/view")
    public ViewTicketResponse viewTicket(@PathVariable String id) {
        return ticketServices.viewTicket(id);
    }


    @PostMapping("/settle")
    public SettleTicketResponse settle(@RequestBody String ticketId) {
        return ticketServices.settle(ticketId);
    }

    }
