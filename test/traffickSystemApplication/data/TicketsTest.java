//package traffickSystemApplication.data;
//
//
//import traffickSystemApplication.data.model.Ticket;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class TicketsTest {
//    private Tickets tickets;
//    private Ticket myticket;
//
//
//    @BeforeEach
//    public void setUp() {
//        tickets = new Tickets();
//        myticket = new Ticket();
//
//
//    }
//    @Test
//    public void testTicketNotAvailable() {
//        assertEquals(0, tickets.count());
//    }
//    @Test
//    public void testAddTicket() {
//        tickets.saveTicket(myticket);
//        assertEquals(1, tickets.count());
//
//    }
//    @Test
//    public void testFindTicketById() {
//        tickets.saveTicket(myticket);
//        assertEquals(1, tickets.count());
//        assertEquals(myticket, tickets.findTicketById(myticket.getId()));
//
//    }
//    @Test
//    public void testDeleteTicketById() {
//        tickets.saveTicket(myticket);
//        tickets.deleteTicketById(1);
//        assertEquals(0, tickets.count());
//    }
//
//    @Test
//    public void testFindAllTicket() {
//        tickets.saveTicket(myticket);
//        Ticket mysticket = new Ticket();
//        tickets.saveTicket(mysticket);
//        tickets.findAllTickets();
//        assertEquals(2, tickets.count());
//
//    }
//    @Test
//    public void  testDeleteAllTicket() {
//        tickets.saveTicket(myticket);
//        Ticket mysticket = new Ticket();;
//        tickets.saveTicket(mysticket);
//        tickets.deleteAllTickets();
//        assertEquals(0, tickets.count());
//    }
//    @Test
//    public void   testDeleteTicket() {
//        tickets.saveTicket(myticket);
//        Ticket mysticket = new Ticket();;
//        tickets.saveTicket(mysticket);
//        tickets.deleteTicket(myticket);
//        tickets.deleteTicket(mysticket);
//        assertEquals(0, tickets.count());
//
//    }
//
//}
