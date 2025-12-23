package traffickSystemApplication.dtos.requests;

import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
public class ViewVehicleRequest {

    private String vehicleId;
    private String officerId;
    private String paidDate;
    private String officerName;

}
