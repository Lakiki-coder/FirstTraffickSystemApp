package traffickSystemApplication.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("officers")
public class Officer {
    @Id
    private String officerId;
    private String officerName;
    private String badgeNumber;



}
