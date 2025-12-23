package traffickSystemApplication.dtos.responses;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import traffickSystemApplication.data.model.Ticket;

import java.util.ArrayList;
import java.util.List;


@Data
public class VehicleResponse {
    private String colour;
    private String model;
    private String name;
    private String id;
    private String chaiseNumber;
    private String year;
    private String plateNumber;
    private List<Ticket> tickets = new ArrayList<>();



}
