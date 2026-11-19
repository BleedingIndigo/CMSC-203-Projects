import java.io.IOException;
import java.util.Scanner;

public class SalesAppDriver {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.println("WELCOME TO THE SALES DATA PROCESSING SYSTEM");

        System.out.print("Enter input filename: ");
        String inputFilename = keyboard.nextLine();

        System.out.print("Enter output filename: ");
        String outputFilename = keyboard.nextLine();

        try {

            double[][] salesData =
                    SalesFileIO.readSalesData(inputFilename);

            System.out.println("\nSales data loaded successfully!");

            System.out.println("\nOVERALL SALES INFORMATION");

            double total = SalesDataUtility.getTotal(salesData);
            double average = SalesDataUtility.getAverage(salesData);

            System.out.println("Overall Sales Total: " + total);
            System.out.println("Overall Sales Average: " + average);

            int count = 0;

            for (int row = 0; row < salesData.length; row++) {
                count += salesData[row].length;
            }

            if (count > 0) {
                System.out.println("Highest Sales Value: " +
                        SalesDataUtility.getHighestInArray(salesData));

                System.out.println("Lowest Sales Value: " +
                        SalesDataUtility.getLowestInArray(salesData));
            }

            System.out.println("\nDEPARTMENT SALES INFORMATION");

            for (int row = 0; row < salesData.length; row++) {

                System.out.println("\nDepartment " + row);

                System.out.println("Total Sales: " +
                        SalesDataUtility.getRowTotal(salesData, row));

                if (salesData[row].length > 0) {
                    System.out.println("Highest Sale: " +
                            SalesDataUtility.getHighestInRow(
                                    salesData, row));

                    System.out.println("Lowest Sale: " +
                            SalesDataUtility.getLowestInRow(
                                    salesData, row));
                }
            }

            System.out.println("\nDAILY SALES INFORMATION");

            int maxColumns = 0;

            for (int row = 0; row < salesData.length; row++) {
                maxColumns = Math.max(
                        maxColumns, salesData[row].length);
            }

            for (int col = 0; col < maxColumns; col++) {

                System.out.println("Day " + col + " Total: " +
                        SalesDataUtility.getColumnTotal(
                                salesData, col));
            }

            SalesFileIO.writeSummary(outputFilename, salesData);

            System.out.println("\nSummary saved successfully!");
            System.out.println("Output file: " + outputFilename);

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());

        } catch (NumberFormatException e) {

            System.out.println("Error: Invalid number in input file.");

        } finally {
            keyboard.close();
        }
    }
}