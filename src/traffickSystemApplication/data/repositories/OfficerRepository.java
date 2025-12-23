package traffickSystemApplication.data.repositories;

import traffickSystemApplication.data.model.Officer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import traffickSystemApplication.dtos.responses.OfficerResponse;

@Repository
public interface OfficerRepository extends MongoRepository<Officer, String> {
    //OfficerResponse save(Officer officer);


}
