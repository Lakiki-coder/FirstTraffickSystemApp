package traffickSystemApplication.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import traffickSystemApplication.dtos.responses.SettleTicketResponse;

import java.time.LocalDateTime;

@Data
@Document("ticket")
public class Ticket {

    @Id
    private String ticketId;
    //@GenerationType()
    private String vehicleName;
    private String offence;
    private String haspaid;
    @DBRef
    private Officer issuer;
    private LocalDateTime dateOfBooking =  LocalDateTime.now();
    private LocalDateTime dateOfPayment =  LocalDateTime.now();
    private String OfficerId;
    private String vehicleId;

    //private boolean isHaspaid;


}