package traffickSystemApplication.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

@Data
@Document("vehicle")
public class Vehicle {

    private String name;
    private String model;
    private String colour;
    private String year;
    private String plateNumber;
    private String chaiseNumber;
    @DBRef
    private List<Ticket> tickets = new ArrayList<>();
    private String count;
    @Id
    private String id;
    private String officerId;
    private String paidDate;
}
