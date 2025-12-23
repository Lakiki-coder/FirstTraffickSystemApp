package traffickSystemApplication.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("owners")
public class Owner {
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    @Id
    private String id;
    private String model;
    private String color;
    private String chassisNumber;


}
