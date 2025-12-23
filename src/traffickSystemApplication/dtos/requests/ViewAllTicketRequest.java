package traffickSystemApplication.dtos.requests;

import lombok.Data;

@Data
public class ViewAllTicketRequest {
        private String hasPaid;
        private String vehicleId;
        private String offence;
        private String amountPaid;
        private String officerId;
        private String paidDate;
        private String officerName;


}
