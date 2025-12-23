package traffickSystemApplication.dtos.requests;

import lombok.Data;

@Data
public class ViewTicketRequest {

    private String vehicleId;
    private String offence;
    private String officerId;
    private String officerName;

}
