package traffickSystemApplication.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import traffickSystemApplication.data.model.Officer;
import traffickSystemApplication.dtos.requests.OfficerRequest;
import org.springframework.beans.factory.annotation.Autowired;
import traffickSystemApplication.dtos.responses.OfficerResponse;
import traffickSystemApplication.services.OfficerService;

@RestController
@RequestMapping("/officers")
public class OfficerController {
    @Autowired
    OfficerService officerService;

    @PostMapping("/register")
    public OfficerResponse registers(@RequestBody OfficerRequest request) {

        return officerService.register(request);
    }

}
