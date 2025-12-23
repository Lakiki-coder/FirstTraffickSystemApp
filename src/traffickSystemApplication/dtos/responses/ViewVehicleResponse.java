package traffickSystemApplication.dtos.responses;

import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
public class ViewVehicleResponse {

    private String id;
    private String officerId;
    private String paidDate;

}
