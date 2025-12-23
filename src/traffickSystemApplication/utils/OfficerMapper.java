package traffickSystemApplication.utils;

import traffickSystemApplication.data.model.Officer;

import traffickSystemApplication.dtos.requests.OfficerRequest;
import traffickSystemApplication.dtos.responses.OfficerResponse;

import java.util.Optional;


public class OfficerMapper {

    public static Optional<Officer> toOfficer(OfficerRequest request) {
        Officer officer = new Officer();
        officer.setOfficerName(request.getOfficerName());
        officer.setBadgeNumber(request.getBadgeNumber());
        return Optional.of(officer);
    }


    public static OfficerResponse response(Officer officer){

        OfficerResponse response = new OfficerResponse();
        response.setOfficerId(officer.getOfficerId());
        response.setOfficerName(officer.getOfficerName());
        response.setBadgeNumber(officer.getBadgeNumber());
        return response;
    }
}
