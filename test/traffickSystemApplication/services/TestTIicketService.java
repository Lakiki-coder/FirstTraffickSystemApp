//package traffickSystemApplication.services;
//
//import traffickSystemApplication.data.model.Offence;
//import traffickSystemApplication.dtos.requests.RegisterVehicleRequest;
//import org.junit.jupiter.api.*;
//import traffickSystemApplication.dtos.requests.*;
//
//public class TestTIicketService {
//
//
//    @Test
//    public void test_issue_ticket() {
//        Vehicles vRepo = new Vehicles();
//        Officers oRepo = new Officers();
//        Tickets tRepo = new Tickets();
//
//        VehicleServicesImpl vService = new VehicleServicesImpl(vRepo);
//        OfficerServicesImpl oService = new OfficerServicesImpl(oRepo);
//        TicketServicesImpl tService = new TicketServicesImpl(tRepo, vRepo, oRepo);
//
//        RegisterVehicleRequest vehicleReq = new RegisterVehicleRequest();
//        vehicleReq.setName("Honda");
//        vehicleReq.setModel("CRV");
//        vehicleReq.setColour("Red");
//        vehicleReq.setChaiseNumber("CH777");
//
//
//        vService.registerVehicle(vehicleReq);
//
//        RegisterOfficerRequest oRequest = new RegisterOfficerRequest();
//        oRequest.setName("Mike");
//        oRequest.setBadgeNumber("BB22");
//
//
//        oService.register(oRequest);
//
//
//        IssueTicketRequest ticketReq = new IssueTicketRequest();
//        ticketReq.setOfficerId(1);
//        ticketReq.setVehicleId(0);
//        ticketReq.setOffence(Offence.NO_SEAT_BELT);
//
//
//        tService.issue(ticketReq);
//
//        assertEquals(1, tRepo.count());
//    }
//
//    @Test
//    public void test_settle_ticket_successfully() {
//        Vehicles vRepo = new Vehicles();
//        Officers oRepo = new Officers();
//        Tickets tRepo = new Tickets();
//
//        VehicleServicesImpl vService = new VehicleServicesImpl(vRepo);
//        OfficerServicesImpl oService = new OfficerServicesImpl(oRepo);
//        TicketServicesImpl tService = new TicketServicesImpl(tRepo, vRepo, oRepo);
//
//        RegisterVehicleRequest vehicleReq = new RegisterVehicleRequest();
//        vehicleReq.setName("Honda");
//        vehicleReq.setModel("CRV");
//        vehicleReq.setColour("Red");
//        vehicleReq.setChaiseNumber("CH777");
//
//
//        vService.registerVehicle(vehicleReq);
//
//        RegisterOfficerRequest oRequest = new RegisterOfficerRequest();
//        oRequest.setName("Mike");
//        oRequest.setBadgeNumber("BB22");
//
//
//        oService.register(oRequest);
//
//
//        IssueTicketRequest ticketReq = new IssueTicketRequest();
//        ticketReq.setOfficerId(1);
//        ticketReq.setVehicleId(0);
//        ticketReq.setOffence(Offence.NO_SEAT_BELT);
//
//
//        tService.issue(ticketReq);
//        tService.settle(1);
//
//        assertEquals(1, tRepo.count());
//    }
//}
//
//
