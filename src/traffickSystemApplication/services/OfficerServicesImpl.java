package traffickSystemApplication.services;

import traffickSystemApplication.data.model.Officer;
import traffickSystemApplication.data.repositories.OfficerRepository;
import traffickSystemApplication.dtos.requests.OfficerRequest;
import traffickSystemApplication.dtos.responses.OfficerResponse;
import traffickSystemApplication.exceptions.officerException.OfficerExistException;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import traffickSystemApplication.utils.OfficerMapper;

import java.util.Optional;

import static traffickSystemApplication.utils.OfficerMapper.response;

@Service
@NoArgsConstructor
public class OfficerServicesImpl implements OfficerService {
    @Autowired
    private OfficerRepository repository;

        public OfficerResponse register(OfficerRequest request) {
            Optional<Officer> officer = OfficerMapper.toOfficer(request);
            if (!officer.isPresent()) throw new  OfficerExistException("Officer already exists");
            Officer savedOfficer = repository.save(officer.get());
            return response(savedOfficer);
        }

    @Override
    public Officer viewOfficer(String id) {
        Optional<Officer> search = repository.findById(id);
        if (search.isPresent()) {
            return search.get();
        }
        throw new OfficerExistException("Officer with id " + id + " does not exist");

    }
//    public Officer viewOfficer(int id) {
//        if (repository.findById(id) == null) {
//            throw new OfficerExistException("Officer missing");
//        }
//        if (repository.findById(id) == null) {
//            throw new VehicleExistException("Vehicle missing");
//        }
//        return repository.findById(id);
//    }

        public void deleteAll() { repository.deleteAll(); }
    }

