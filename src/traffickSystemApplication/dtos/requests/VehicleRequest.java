package traffickSystemApplication.dtos.requests;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import traffickSystemApplication.data.model.Ticket;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class VehicleRequest {


    private String name;
    private String model;
    private String colour;
    private String chaiseNumber;
    private String year;
    private String plateNumber;
    private String ticket;
    private String count;
    private String officerId;
    private LocalDateTime paidDate = LocalDateTime.now();
    private List<Ticket> tickets = new ArrayList<>();


    }