import java.io.*;
import java.util.ArrayList;

public class SalesFileIO {

    public static double[][] readSalesData(String filename)
            throws IOException {

        ArrayList<double[]> rows = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] values = line.split("\\s+");

                double[] currentRow = new double[values.length];

                for (int i = 0; i < values.length; i++) {
                    currentRow[i] = Double.parseDouble(values[i]);
                }

                rows.add(currentRow);
            }
        }

        double[][] data = new double[rows.size()][];

        for (int i = 0; i < rows.size(); i++) {
            data[i] = rows.get(i);
        }

        return data;
    }

    public static void writeSummary(String filename, double[][] data)
            throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filename))) {

            writer.write("SALES SUMMARY REPORT");
            writer.newLine();
            writer.newLine();

            writer.write("DEPARTMENT SALES INFORMATION");
            writer.newLine();

            for (int row = 0; row < data.length; row++) {

                double departmentTotal =
                        SalesDataUtility.getRowTotal(data, row);

                writer.write("Department " + row);
                writer.newLine();

                writer.write("Total Sales: " + departmentTotal);
                writer.newLine();

                if (data[row].length > 0) {

                    double highest =
                            SalesDataUtility.getHighestInRow(data, row);

                    double lowest =
                            SalesDataUtility.getLowestInRow(data, row);

                    writer.write("Highest Sale: " + highest);
                    writer.newLine();

                    writer.write("Lowest Sale: " + lowest);
                    writer.newLine();
                } else {
                    writer.write("No sales recorded.");
                    writer.newLine();
                }

                writer.newLine();
            }

            writer.write("DAILY SALES INFORMATION");
            writer.newLine();

            int maxColumns = 0;

            for (int row = 0; row < data.length; row++) {
                if (data[row].length > maxColumns) {
                    maxColumns = data[row].length;
                }
            }

            for (int col = 0; col < maxColumns; col++) {

                double dailyTotal =
                        SalesDataUtility.getColumnTotal(data, col);

                writer.write("Day " + col + " Total: " + dailyTotal);
                writer.newLine();
            }

            writer.newLine();

            writer.write("OVERALL SALES INFORMATION");
            writer.newLine();

            double total = SalesDataUtility.getTotal(data);
            double average = SalesDataUtility.getAverage(data);

            writer.write("Overall Sales Total: " + total);
            writer.newLine();

            writer.write("Overall Sales Average: " + average);
            writer.newLine();

            int count = 0;

            for (int row = 0; row < data.length; row++) {
                count += data[row].length;
            }

            if (count > 0) {

                double highest =
                        SalesDataUtility.getHighestInArray(data);

                double lowest =
                        SalesDataUtility.getLowestInArray(data);

                writer.write("Highest Sales Value: " + highest);
                writer.newLine();

                writer.write("Lowest Sales Value: " + lowest);
                writer.newLine();
            } else {
                writer.write("No sales values available.");
                writer.newLine();
            }
        }
    }
}
