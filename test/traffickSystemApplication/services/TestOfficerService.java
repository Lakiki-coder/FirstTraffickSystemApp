//package traffickSystemApplication.services;
//
//import org.junit.jupiter.api.*;
//import traffickSystemApplication.services.*;
//import traffickSystemApplication.data.repositories.*;
//import traffickSystemApplication.dtos.requests.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//public class TestOfficerService {
//
//
//    @Test
//    public void test_register_officer() {
//
//        Officers repo = new Officers();
//        OfficerServicesImpl service = new OfficerServicesImpl(repo);
//        RegisterOfficerRequest request = new RegisterOfficerRequest();
//        request.setName("John");
//        request.setBadgeNumber("BG44");
//
//
//        assertEquals(1, service.register(request).getOfficerId());
//    }
//}
