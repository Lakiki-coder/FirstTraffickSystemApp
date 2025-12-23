package traffickSystemApplication.dtos.responses;

import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
public class ViewTicketResponse {
    private String vehicleId;
    private String offence;
    private String officerId;
    private String officerName;
}
