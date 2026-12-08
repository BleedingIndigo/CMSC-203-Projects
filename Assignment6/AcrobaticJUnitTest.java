import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AcrobaticJUnitTest {

    @Test
    public void testConstructorAndGetters() {
        Acrobatic acrobat = new Acrobatic("Amy", 25, 3, "Performer", "images/acrobat.png");

        assertEquals("Amy", acrobat.getName());
        assertEquals(25, acrobat.getAge());
        assertEquals(3, acrobat.getYearsWorked());
        assertEquals("Performer", acrobat.getJob());
        assertEquals("images/acrobat.png", acrobat.getImagePath());
    }

    @Test
    public void testToString() {
        Acrobatic acrobat = new Acrobatic("Amy", 25, 3, "Performer", "images/acrobat.png");

        assertTrue(acrobat.toString().contains("Acrobatic"));
        assertTrue(acrobat.toString().contains("Amy"));
    }
}