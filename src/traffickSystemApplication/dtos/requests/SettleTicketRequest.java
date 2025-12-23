package traffickSystemApplication.dtos.requests;

import lombok.Data;

@Data

public class SettleTicketRequest {

    private String OwnerName;
    private String VehicleName;
    private String Ticket;
    private String Date;
    private String amount;
}
