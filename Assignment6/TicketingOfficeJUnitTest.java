import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    @Test
    public void testConstructorAndGetters() {
        TicketingOffice office = new TicketingOffice("White", 20.0, 15.0, "images/office.png");

        assertEquals("White", office.getColor());
        assertEquals(20.0, office.getLength(), 0.001);
        assertEquals(15.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
        assertEquals("images/office.png", office.getImagePath());
    }

    @Test
    public void testSetters() {
        TicketingOffice office = new TicketingOffice("White", 20.0, 15.0, "images/office.png");

        office.setColor("Gray");
        office.setSize(25.0, 18.0);
        office.setBuildingType("Ticket Booth");

        assertEquals("Gray", office.getColor());
        assertEquals(25.0, office.getLength(), 0.001);
        assertEquals(18.0, office.getWidth(), 0.001);
        assertEquals("Ticket Booth", office.getBuildingType());
    }

    @Test
    public void testToString() {
        TicketingOffice office = new TicketingOffice("White", 20.0, 15.0, "images/office.png");

        assertTrue(office.toString().contains("Ticketing Office"));
        assertTrue(office.toString().contains("White"));
    }
}