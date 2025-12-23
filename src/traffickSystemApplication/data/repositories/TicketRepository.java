package traffickSystemApplication.data.repositories;


import traffickSystemApplication.data.model.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import traffickSystemApplication.dtos.responses.ViewAllTicketResponse;

@Repository
public interface TicketRepository extends MongoRepository<Ticket, String> {
    //ViewAllTicketResponse findById(String id);


}
