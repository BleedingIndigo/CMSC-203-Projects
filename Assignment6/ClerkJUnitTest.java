import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ClerkJUnitTest {

    @Test
    public void testConstructorAndGetters() {
        Clerk clerk = new Clerk("Bob", 30, 4, "Ticket Clerk", "images/clerk.png");

        assertEquals("Bob", clerk.getName());
        assertEquals(30, clerk.getAge());
        assertEquals(4, clerk.getYearsWorked());
        assertEquals("Ticket Clerk", clerk.getJob());
        assertEquals("images/clerk.png", clerk.getImagePath());
    }

    @Test
    public void testToString() {
        Clerk clerk = new Clerk("Bob", 30, 4, "Ticket Clerk", "images/clerk.png");

        assertTrue(clerk.toString().contains("Clerk"));
        assertTrue(clerk.toString().contains("Bob"));
    }
}