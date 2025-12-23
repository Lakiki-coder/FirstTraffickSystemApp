package traffickSystemApplication.dtos.responses;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data

public class SettleTicketResponse {


    private String OwnerName;
    private String VehicleName;
    private String Ticket;
    private String Date;
    private String amount;
    private boolean haspaid;
    private LocalDateTime DateOfPayment = LocalDateTime.now();


    public void setDateOfPaymant(LocalDateTime dateOfPayment) {
    }
}
