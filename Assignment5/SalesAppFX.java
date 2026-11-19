import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import java.io.File;
import java.io.IOException;

public class SalesAppFX extends Application {

    private double[][] salesData;

    private TextField inputField;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Sales Data Processing System");

        Label inputLabel = new Label("Input Filename:");

        inputField = new TextField();
        inputField.setPromptText("Enter or select input file");

        Button browseButton = new Button("Browse");
        Button processButton = new Button("Load & Process");
        Button saveButton = new Button("Save Summary");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefRowCount(20);

        browseButton.setOnAction(e -> {

            FileChooser fileChooser = new FileChooser();

            fileChooser.setTitle("Select Input File");

            File selectedFile =
                    fileChooser.showOpenDialog(primaryStage);

            if (selectedFile != null) {
                inputField.setText(selectedFile.getAbsolutePath());
            }
        });

        processButton.setOnAction(e -> {

            String filename = inputField.getText().trim();

            if (filename.isEmpty()) {
                outputArea.setText("Please enter an input filename.");
                return;
            }

            try {

                salesData = SalesFileIO.readSalesData(filename);

                outputArea.clear();

                outputArea.appendText("SALES SUMMARY\n");
                outputArea.appendText("====================\n\n");

                outputArea.appendText("DEPARTMENT SALES INFORMATION\n");

                for (int row = 0; row < salesData.length; row++) {

                    outputArea.appendText("\nDepartment " + row + "\n");

                    double total =
                            SalesDataUtility.getRowTotal(salesData, row);

                    outputArea.appendText("Total Sales: " +
                            total + "\n");

                    if (salesData[row].length > 0) {

                        double highest =
                                SalesDataUtility.getHighestInRow(
                                        salesData, row);

                        double lowest =
                                SalesDataUtility.getLowestInRow(
                                        salesData, row);

                        outputArea.appendText("Highest Sale: " +
                                highest + "\n");

                        outputArea.appendText("Lowest Sale: " +
                                lowest + "\n");
                    } else {
                        outputArea.appendText("No sales recorded.\n");
                    }
                }

                outputArea.appendText("\nDAILY SALES INFORMATION\n");

                int maxColumns = 0;

                for (int row = 0; row < salesData.length; row++) {
                    maxColumns = Math.max(
                            maxColumns, salesData[row].length);
                }

                for (int col = 0; col < maxColumns; col++) {

                    double dailyTotal =
                            SalesDataUtility.getColumnTotal(
                                    salesData, col);

                    outputArea.appendText("Day " + col +
                            " Total: " + dailyTotal + "\n");
                }

                outputArea.appendText("\nOVERALL SALES INFORMATION\n");

                double total =
                        SalesDataUtility.getTotal(salesData);

                double average =
                        SalesDataUtility.getAverage(salesData);

                outputArea.appendText("Overall Sales Total: " +
                        total + "\n");

                outputArea.appendText("Overall Sales Average: " +
                        average + "\n");

                int count = 0;

                for (int row = 0; row < salesData.length; row++) {
                    count += salesData[row].length;
                }

                if (count > 0) {

                    double highest =
                            SalesDataUtility.getHighestInArray(salesData);

                    double lowest =
                            SalesDataUtility.getLowestInArray(salesData);

                    outputArea.appendText("Highest Sales Value: " +
                            highest + "\n");

                    outputArea.appendText("Lowest Sales Value: " +
                            lowest + "\n");
                }

                outputArea.appendText(
                        "\nSales data processed successfully!");

            } catch (IOException ex) {

                salesData = null;

                outputArea.setText(
                        "Error reading file: " + ex.getMessage());

            } catch (NumberFormatException ex) {

                salesData = null;

                outputArea.setText(
                        "Error: Invalid number in sales data file.");

            }
        });

        saveButton.setOnAction(e -> {

            if (salesData == null) {

                outputArea.appendText(
                        "\nPlease load sales data first.");

            } else {

                FileChooser fileChooser = new FileChooser();

                fileChooser.setTitle("Save Sales Summary");

                fileChooser.setInitialFileName("sales_summary.txt");

                File selectedFile =
                        fileChooser.showSaveDialog(primaryStage);

                if (selectedFile != null) {

                    try {

                        SalesFileIO.writeSummary(
                                selectedFile.getAbsolutePath(),
                                salesData);

                        outputArea.appendText(
                                "\n\nSummary saved successfully!");

                    } catch (IOException ex) {

                        outputArea.appendText(
                                "\nError saving file: " +
                                        ex.getMessage());
                    }
                }
            }
        });

        HBox inputLayout = new HBox(10,
                inputLabel, inputField, browseButton);

        HBox buttonLayout = new HBox(10,
                processButton, saveButton);

        VBox layout = new VBox(10,
                inputLayout, buttonLayout, outputArea);

        layout.setPadding(new Insets(15));

        Scene scene = new Scene(layout, 650, 550);

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}