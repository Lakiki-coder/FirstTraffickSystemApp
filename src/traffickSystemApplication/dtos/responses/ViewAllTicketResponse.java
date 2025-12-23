package traffickSystemApplication.dtos.responses;

import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
public class ViewAllTicketResponse {
    private String hasPaid;
    private String vehicleId;
    private String offence;
    private String amountPaid;
    private String officerId;
    private String paidDate;
    private String officerName;


}
