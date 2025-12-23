package traffickSystemApplication.services;

import traffickSystemApplication.data.model.Officer;
import traffickSystemApplication.dtos.requests.OfficerRequest;
import traffickSystemApplication.dtos.responses.OfficerResponse;

public interface OfficerService {
    OfficerResponse register(OfficerRequest request);
    Officer viewOfficer(String id);
    void deleteAll();
}
