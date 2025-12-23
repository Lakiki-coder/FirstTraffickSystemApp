package traffickSystemApplication.dtos.responses;

import traffickSystemApplication.data.model.Offence;
import lombok.Data;
import traffickSystemApplication.data.model.Officer;

import java.time.LocalDateTime;

@Data
public class IssueTicketResponse {
    private String offence;
    private String officerId;
    private String vehicleId;
    private String ticketId;
    private String vehicleName;
    private String haspaid;
    private Officer issuer;
    private LocalDateTime dateOfBooking =  LocalDateTime.now();
    private LocalDateTime dateOfPayment =  LocalDateTime.now();
    private String OfficerId;

}
