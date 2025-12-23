//package traffickSystemApplication.data;
//
//
//
//import traffickSystemApplication.data.model.Vehicle;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class VehiclesTest {
//    private Vehicles vehicles;
//
//
//    @BeforeEach
//    public void setUp() {
//        vehicles = new Vehicles();
//
//    }
//
//
//    @Test
//    public void testNotAvailable() {
//        assertEquals(0, vehicles.count());
//    }
//
//    @Test
//    public void testaddVehicle() {
//        Vehicle myVehicle = new Vehicle();
//        vehicles.save(myVehicle);
//        assertEquals(1, vehicles.count());
//    }
//
//    @Test
//    public void testFindVehicleById() {
//        Vehicle myVehicle = new Vehicle();
//        vehicles.save(myVehicle);
//        assertEquals(1, vehicles.count());
//        assertEquals(myVehicle, vehicles.findById(myVehicle.getId()));
//
//    }
//
//    @Test
//    public void testDeleteVehicleById() {
//        Vehicle myVehicle = new Vehicle();
//        vehicles.save(myVehicle);
//        vehicles.deleteById(1);
//        assertEquals(1, vehicles.count());
//    }
//
//    @Test
//    public void testFindAllVehicles() {
//        Vehicle myVehicle = new Vehicle();
//        vehicles.save(myVehicle);
//        Vehicle mVehicle = new Vehicle();
//        vehicles.save(mVehicle);
//        assertEquals(2, vehicles.count());
//
//    }
//
//    @Test
//    public void testDeleteAllVehicle() {
//        Vehicle myVehicle = new Vehicle();
//        vehicles.save(myVehicle);
//        Vehicle mVehicle = new Vehicle();
//        vehicles.save(mVehicle);
//        vehicles.deleteAll();
//        assertEquals(0, vehicles.count());
//    }
//
//    @Test
//    public void testDeleteVehicle() {
//        Vehicle myVehicle = new Vehicle();
//        vehicles.save(myVehicle);
//        Vehicle mVehicle = new Vehicle();
//        vehicles.save(mVehicle);
//        vehicles.delete(myVehicle);
//        vehicles.delete(mVehicle);
//        assertEquals(0, vehicles.count());
//
//    }
//    @Test
//    public void testChaiseNumber() {
//        Vehicle myVehicle = new Vehicle();
//        myVehicle.setChaiseNumber("1234");
//        assertEquals("1234", myVehicle.getChaiseNumber());
//    }
//
//@AfterEach
//    public void tearDown() {
//    vehicles.deleteAll();
//}
//
//
//}
