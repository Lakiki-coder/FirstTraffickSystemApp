//package traffickSystemApplication.services;
//
//
//import org.junit.jupiter.api.*;
//
//import traffickSystemApplication.data.repositories.*;
//import traffickSystemApplication.dtos.requests.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//
//public class TestVehicleService {
//
//
//
//    @Test
//    public void test_register_vehicle() {
//
//        Vehicles repo = new Vehicles();
//        VehicleServicesImpl service = new VehicleServicesImpl(repo);
//        VehicleRepository vehicleRepository = new Vehicles();
//        RegisterVehicleRequest request = new RegisterVehicleRequest();
//        request.setName("Toyota");
//        request.setModel("Camry");
//        request.setColour("Black");
//        request.setChaiseNumber("CHI123");
//        service.registerVehicle(request);
//        assertEquals(1,vehicleRepository.count());
//        vehicleRepository.deleteAll();
//
//    }
//}
