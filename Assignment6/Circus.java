
import java.util.ArrayList;
import java.util.List;

public class Circus {

    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }

    public void addBuilding(Building building) {
        buildings.add(building);
    }

    public void displayAllBuildings() {
        for (Building building : buildings) {
            System.out.println(building);
        }
    }

    public void addPerson(Person person) {
        persons.add(person);
    }

    public void displayAllPersons() {
        for (Person person : persons) {
            System.out.println(person);
        }
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void displayAllAnimals() {
        for (Animal animal : animals) {
            System.out.println(animal);
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int smallest = i;

            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(smallest).getAge()) {
                    smallest = j;
                }
            }

            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallest));
            animals.set(smallest, temp);
        }

        displayAllAnimals();
    }

    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int smallest = i;

            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(
                        animals.get(smallest).getName()) < 0) {
                    smallest = j;
                }
            }

            Animal temp = animals.get(i);
            animals.set(i, animals.get(smallest));
            animals.set(smallest, temp);
        }

        displayAllAnimals();
    }

    public void searchAnimalByName(String name) {
        boolean found = false;

        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                System.out.println(animal);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Animal not found.");
        }
    }
}
