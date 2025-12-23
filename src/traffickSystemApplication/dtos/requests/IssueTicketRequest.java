package traffickSystemApplication.dtos.requests;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import traffickSystemApplication.data.model.Offence;
import lombok.Data;
import traffickSystemApplication.data.model.Officer;

import java.time.LocalDateTime;

@Data
public class IssueTicketRequest {

        private String vehicleId;
        private String offence;
        private String ticketId;
        private String vehicleName;
        private String haspaid;
        private Officer issuer;
        private LocalDateTime dateOfBooking =  LocalDateTime.now();
        private LocalDateTime dateOfPayment =  LocalDateTime.now();
        private String OfficerId;



}
