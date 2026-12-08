
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.File;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

public class CircusDriverApp_GUI extends Application {

    private Circus circus = new Circus();
    private VBox animalListBox;
    private TextArea outputArea;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Bob's Circus Management System");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(500);

        Button addAnimalBtn = new Button("Add Animal");
        Button addPersonBtn = new Button("Add Person");
        Button addBuildingBtn = new Button("Add Building");
        Button ticketBtn = new Button("Generate Ticket");

        Button displayAnimalsBtn = new Button("Display All Animals");
        Button displayPersonsBtn = new Button("Display All Persons");
        Button displayBuildingsBtn = new Button("Display All Buildings");

        Button sortAgeBtn = new Button("Sort Animals by Age");
        Button sortNameBtn = new Button("Sort Animals by Name");
        Button searchBtn = new Button("Search Animal by Name");
        Button exitBtn = new Button("Exit");

        FlowPane menu = new FlowPane(10, 10,
                addAnimalBtn, addPersonBtn, addBuildingBtn, ticketBtn,
                displayAnimalsBtn, displayPersonsBtn, displayBuildingsBtn,
                sortAgeBtn, sortNameBtn, searchBtn, exitBtn);

        menu.setAlignment(Pos.CENTER);

        VBox leftPanel = new VBox(10, menu, outputArea);
        leftPanel.setPrefWidth(600);

        animalListBox = new VBox(8);
        animalListBox.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(animalListBox);
        scrollPane.setFitToWidth(true);

        VBox animalPanel = new VBox(8,
                new Label("Image + Details"), scrollPane);
        animalPanel.setPadding(new Insets(10));
        animalPanel.setStyle("-fx-border-color: gray;");

        HBox root = new HBox(15, leftPanel, animalPanel);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 1100, 650));
        stage.show();

        addAnimalBtn.setOnAction(e -> handleAddAnimal());
        addPersonBtn.setOnAction(e -> handleAddPerson());
        addBuildingBtn.setOnAction(e -> handleAddBuilding());
        ticketBtn.setOnAction(e -> handleGenerateTicket());

        displayAnimalsBtn.setOnAction(e -> {
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });

        displayPersonsBtn.setOnAction(e -> {
            displayPersonsWithImages();
            outputArea.setText(captureConsole(circus::displayAllPersons));
        });

        displayBuildingsBtn.setOnAction(e -> {
            displayBuildingsWithImages();
            outputArea.setText(captureConsole(circus::displayAllBuildings));
        });

        sortAgeBtn.setOnAction(e -> {
            circus.sortAnimalsByAge();
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });

        sortNameBtn.setOnAction(e -> {
            circus.sortAnimalsByName();
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });

        searchBtn.setOnAction(e -> handleSearchAnimal());
        exitBtn.setOnAction(e -> stage.close());
    }

    private void handleAddAnimal() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(
                "Dog", "Dog", "Horse", "Bird", "Lion");

        dialog.setHeaderText("Select Animal Type");

        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        String name = inputText("Enter name:");
        if (name == null) return;

        int age = inputInt("Enter age:");
        String species = inputText("Enter species:");
        String color = inputText("Enter color:");
        String imagePath = inputText("Enter image file path:");

        if (species == null || color == null || imagePath == null) return;

        Animal animal = switch (type.get()) {
            case "Dog" -> new Dog(name, age, species, color, imagePath);
            case "Horse" -> new Horse(name, age, species, color, imagePath);
            case "Bird" -> new Bird(name, age, species, color, imagePath);
            case "Lion" -> new Lion(name, age, species, color, imagePath);
            default -> null;
        };

        if (animal != null) {
            circus.addAnimal(animal);
            outputArea.setText("Animal added successfully!");
        }
    }

    private void handleAddPerson() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(
                "Clerk", "Clerk", "Acrobatic");

        dialog.setHeaderText("Select Person Type");

        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        String name = inputText("Enter name:");
        if (name == null) return;

        int age = inputInt("Enter age:");
        String job = inputText("Enter job:");
        int yearsWorked = inputInt("Enter years worked:");
        String imagePath = inputText("Enter image file path:");

        if (job == null || imagePath == null) return;

        Person person;

        if (type.get().equals("Clerk")) {
            person = new Clerk(name, age, yearsWorked, job, imagePath);
        } else {
            person = new Acrobatic(name, age, yearsWorked, job, imagePath);
        }

        circus.addPerson(person);
        outputArea.setText("Person added successfully!");
    }

    private void handleAddBuilding() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(
                "Arena", "Arena", "Ticketing Office");

        dialog.setHeaderText("Select Building Type");

        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        String color = inputText("Enter building color:");
        if (color == null) return;

        double length = inputDouble("Enter building length:");
        double width = inputDouble("Enter building width:");

        String imagePath = inputText("Enter image file path:");
        if (imagePath == null) return;

        Building building;

        if (type.get().equals("Arena")) {
            building = new Arena(color, length, width, imagePath);
        } else {
            building = new TicketingOffice(color, length, width, imagePath);
        }

        circus.addBuilding(building);
        outputArea.setText("Building added successfully!");
    }

    private void displayAnimalsWithImages() {
        animalListBox.getChildren().clear();

        for (Animal animal : circus.getAnimals()) {
            VBox item = new VBox(5);

            ImageView imageView = createImage(animal.getImagePath());

            Label details = new Label(animal.toString());

            item.getChildren().addAll(imageView, details);
            item.setStyle("-fx-border-color: lightgray; -fx-padding: 8;");

            animalListBox.getChildren().add(item);
        }
    }

    private void displayPersonsWithImages() {
        animalListBox.getChildren().clear();

        for (Person person : circus.getPersons()) {
            VBox item = new VBox(5);

            ImageView imageView = createImage(person.getImagePath());
            Label details = new Label(person.toString());

            item.getChildren().addAll(imageView, details);
            item.setStyle("-fx-border-color: lightgray; -fx-padding: 8;");

            animalListBox.getChildren().add(item);
        }
    }

    private void displayBuildingsWithImages() {
        animalListBox.getChildren().clear();

        for (Building building : circus.getBuildings()) {
            VBox item = new VBox(5);

            ImageView imageView = createImage(building.getImagePath());
            Label details = new Label(building.toString());

            item.getChildren().addAll(imageView, details);
            item.setStyle("-fx-border-color: lightgray; -fx-padding: 8;");

            animalListBox.getChildren().add(item);
        }
    }

    private ImageView createImage(String path) {
        ImageView view = new ImageView();

        File file = new File(path);

        if (file.exists()) {
            Image image = new Image(file.toURI().toString());
            view.setImage(image);
            view.setFitWidth(150);
            view.setFitHeight(120);
            view.setPreserveRatio(true);
        }

        return view;
    }

    private void handleSearchAnimal() {
        String name = inputText("Enter animal name to search:");

        if (name == null) return;

        outputArea.setText(captureConsole(
                () -> circus.searchAnimalByName(name)));

        displayAnimalsWithImages();
    }

    private double calculateTicketPrice(
            String dayOfWeek,
            double basePrice,
            String seatLevel,
            double customerDiscount) {

        double seatPrice = switch (seatLevel) {
            case "Lower Level" -> basePrice * 1.5;
            case "T-Level" -> basePrice * 1.25;
            case "Upper Level" -> basePrice;
            default -> basePrice;
        };

        double weekdayDiscount =
                DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();

        return seatPrice * (1 - weekdayDiscount)
                * (1 - customerDiscount);
    }

    private String getSingleTicketDetails(
            String dayOfWeek,
            double basePrice,
            String seatLevel,
            double customerDiscount) {

        double weekdayDiscount =
                DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();

        double seatPrice = switch (seatLevel) {
            case "Lower Level" -> basePrice * 1.5;
            case "T-Level" -> basePrice * 1.25;
            case "Upper Level" -> basePrice;
            default -> basePrice;
        };

        double finalPrice = calculateTicketPrice(
                dayOfWeek, basePrice, seatLevel, customerDiscount);

        return String.format(
                "Day: %s%nBase Price: $%.2f%nSeat Level: %s%n"
                + "Seat Price: $%.2f%nWeekday Discount: %.0f%%%n"
                + "Customer Discount: %.0f%%%nFinal Price Per Ticket: $%.2f%n",
                dayOfWeek, basePrice, seatLevel, seatPrice,
                weekdayDiscount * 100,
                customerDiscount * 100, finalPrice);
    }

    private void handleGenerateTicket() {
        animalListBox.getChildren().clear();

        StringBuilder details = new StringBuilder();
        details.append("Ticket Calculation Details:\n");
        details.append("---------------------------\n");

        boolean moreTickets = true;

        while (moreTickets) {
            List<String> dayChoices = new ArrayList<>();

            for (DayOfWeek day : DayOfWeek.values()) {
                dayChoices.add(day.name());
            }

            ChoiceDialog<String> dayDialog =
                    new ChoiceDialog<>("MONDAY", dayChoices);

            dayDialog.setHeaderText("Select Day of Week");

            Optional<String> day = dayDialog.showAndWait();
            if (day.isEmpty()) break;

            List<String> customerChoices = List.of(
                    "Child (10% discount)",
                    "Student (10% discount)",
                    "Adult",
                    "Senior (5% discount)");

            ChoiceDialog<String> customerDialog =
                    new ChoiceDialog<>(customerChoices.get(0), customerChoices);

            customerDialog.setHeaderText("Select Customer Type");

            Optional<String> customer = customerDialog.showAndWait();
            if (customer.isEmpty()) break;

            double discount = switch (customer.get()) {
                case "Child (10% discount)",
                     "Student (10% discount)" -> 0.10;
                case "Senior (5% discount)" -> 0.05;
                default -> 0.0;
            };

            List<String> seats = List.of(
                    "Lower Level", "T-Level", "Upper Level");

            ChoiceDialog<String> seatDialog =
                    new ChoiceDialog<>("Lower Level", seats);

            seatDialog.setHeaderText("Select Seat Level");

            Optional<String> seat = seatDialog.showAndWait();
            if (seat.isEmpty()) break;

            double basePrice = inputDouble("Enter base price:");
            int count = inputInt("Enter number of tickets:");

            if (count <= 0 || basePrice < 0) {
                showMessage("Enter a positive ticket count and valid price.");
                continue;
            }

            double singlePrice = calculateTicketPrice(
                    day.get(), basePrice, seat.get(), discount);

            double total = singlePrice * count;

            details.append("Customer Type: ").append(customer.get()).append("\n");
            details.append(getSingleTicketDetails(
                    day.get(), basePrice, seat.get(), discount));
            details.append("Number of Tickets: ").append(count).append("\n");
            details.append(String.format("Total Price: $%.2f%n", total));
            details.append("---------------------------\n");

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setHeaderText("Do you want to add more tickets?");
            alert.setContentText("Select Yes or No.");

            ButtonType yes = new ButtonType("Yes");
            ButtonType no = new ButtonType("No");

            alert.getButtonTypes().setAll(yes, no);

            Optional<ButtonType> answer = alert.showAndWait();

            moreTickets = answer.isPresent() && answer.get() == yes;
        }

        details.append("\nEnjoy the show!");
        outputArea.setText(details.toString());
    }

    private String inputText(String message) {
        TextInputDialog dialog = new TextInputDialog();

        dialog.setHeaderText(message);

        Optional<String> result = dialog.showAndWait();

        return result.orElse(null);
    }

    private int inputInt(String message) {
        while (true) {
            String value = inputText(message);

            if (value == null) return 0;

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                showMessage("Please enter a valid whole number.");
            }
        }
    }

    private double inputDouble(String message) {
        while (true) {
            String value = inputText(message);

            if (value == null) return 0;

            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                showMessage("Please enter a valid number.");
            }
        }
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private String captureConsole(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(original);
        }

        return output.toString();
    }
}
