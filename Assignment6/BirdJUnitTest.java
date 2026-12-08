import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.*;

public class BirdJUnitTest {

    private Bird bird;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    @BeforeEach
    public void setUp() {
        bird = new Bird("Polly", 2, "Parrot", "Green", "images/bird.png");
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
        assertEquals("Polly", bird.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(2, bird.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Parrot", bird.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Green", bird.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/bird.png", bird.getImagePath());
    }

    @Test
    public void testMakeSound() {
        bird.makeSound();
        assertFalse(output.toString().isEmpty());
    }

    @Test
    public void testMove() {
        bird.move();
        assertFalse(output.toString().isEmpty());
    }

    @Test
    public void testToString() {
        assertTrue(bird.toString().contains("Polly"));
    }
}