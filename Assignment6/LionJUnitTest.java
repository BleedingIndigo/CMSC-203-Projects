import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.*;

public class LionJUnitTest {

    private Lion lion;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    @BeforeEach
    public void setUp() {
        lion = new Lion("Simba", 5, "African Lion", "Gold", "images/lion.png");
        output = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(5, lion.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("African Lion", lion.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Gold", lion.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/lion.png", lion.getImagePath());
    }

    @Test
    public void testMakeSound() {
        lion.makeSound();
        assertFalse(output.toString().isEmpty());
    }

    @Test
    public void testMove() {
        lion.move();
        assertFalse(output.toString().isEmpty());
    }

    @Test
    public void testToString() {
        assertTrue(lion.toString().contains("Simba"));
    }
}