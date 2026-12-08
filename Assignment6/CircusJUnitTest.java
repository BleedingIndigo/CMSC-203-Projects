import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

public class CircusJUnitTest {

    @Test
    public void testConstructor() {
        Circus circus = new Circus();

        assertNotNull(circus.getAnimals());
        assertNotNull(circus.getPersons());
        assertNotNull(circus.getBuildings());

        assertTrue(circus.getAnimals().isEmpty());
        assertTrue(circus.getPersons().isEmpty());
        assertTrue(circus.getBuildings().isEmpty());
    }

    @Test
    public void testAddAnimal() {
        Circus circus = new Circus();
        Dog dog = new Dog("Buddy", 3, "Canine", "Black", "dog.png");

        circus.addAnimal(dog);

        assertEquals(1, circus.getAnimals().size());
        assertSame(dog, circus.getAnimals().get(0));
    }

    @Test
    public void testAddPerson() {
        Circus circus = new Circus();
        Clerk clerk = new Clerk("Bob", 30, 4, "Ticket Clerk", "clerk.png");

        circus.addPerson(clerk);

        assertEquals(1, circus.getPersons().size());
        assertSame(clerk, circus.getPersons().get(0));
    }

    @Test
    public void testAddBuilding() {
        Circus circus = new Circus();
        Arena arena = new Arena("Red", 100, 50, "arena.png");

        circus.addBuilding(arena);

        assertEquals(1, circus.getBuildings().size());
        assertSame(arena, circus.getBuildings().get(0));
    }

    @Test
    public void testSortAnimalsByAge() {
        Circus circus = new Circus();

        Dog older = new Dog("Zed", 8, "Canine", "Black", "dog.png");
        Horse younger = new Horse("Ace", 2, "Mustang", "Brown", "horse.png");

        circus.addAnimal(older);
        circus.addAnimal(younger);
        circus.sortAnimalsByAge();

        assertEquals(younger, circus.getAnimals().get(0));
        assertEquals(older, circus.getAnimals().get(1));
    }

    @Test
    public void testSortAnimalsByName() {
        Circus circus = new Circus();

        Dog zed = new Dog("Zed", 3, "Canine", "Black", "dog.png");
        Horse ace = new Horse("Ace", 4, "Mustang", "Brown", "horse.png");

        circus.addAnimal(zed);
        circus.addAnimal(ace);
        circus.sortAnimalsByName();

        assertEquals(ace, circus.getAnimals().get(0));
        assertEquals(zed, circus.getAnimals().get(1));
    }
}