/*Class: CMSC203 CRN XXXX
 * Class: CMSC203 
 * Instructor:Ahmed Tarek
 * Description:Write a Java program that processes sales data for multiple departments over multiple days.
 * Due: 11/18/2026
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here:Yizhu Wang
*/
public class SalesDataUtility {

    public static double getTotal(double[][] data) {
        double total = 0;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                total += data[row][col];
            }
        }

        return total;
    }

    public static double getAverage(double[][] data) {
        double total = 0;
        int count = 0;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                total += data[row][col];
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

    public static double getRowTotal(double[][] data, int row) {
        if (row < 0 || row >= data.length) {
            throw new IllegalArgumentException("Invalid row.");
        }

        double total = 0;

        for (int col = 0; col < data[row].length; col++) {
            total += data[row][col];
        }

        return total;
    }

    public static double getColumnTotal(double[][] data, int col) {
        if (col < 0) {
            throw new IllegalArgumentException("Invalid column.");
        }

        double total = 0;

        for (int row = 0; row < data.length; row++) {
            if (col < data[row].length) {
                total += data[row][col];
            }
        }

        return total;
    }

    public static double getHighestInRow(double[][] data, int row) {
        if (row < 0 || row >= data.length || data[row].length == 0) {
            throw new IllegalArgumentException("Invalid or empty row.");
        }

        double highest = data[row][0];

        for (int col = 0; col < data[row].length; col++) {
            if (data[row][col] > highest) {
                highest = data[row][col];
            }
        }

        return highest;
    }

    public static double getLowestInRow(double[][] data, int row) {
        if (row < 0 || row >= data.length || data[row].length == 0) {
            throw new IllegalArgumentException("Invalid or empty row.");
        }

        double lowest = data[row][0];

        for (int col = 0; col < data[row].length; col++) {
            if (data[row][col] < lowest) {
                lowest = data[row][col];
            }
        }

        return lowest;
    }

    public static double getHighestInArray(double[][] data) {
        boolean found = false;
        double highest = 0;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (!found || data[row][col] > highest) {
                    highest = data[row][col];
                    found = true;
                }
            }
        }

        if (!found) {
            throw new IllegalArgumentException("No sales data available.");
        }

        return highest;
    }

    public static double getLowestInArray(double[][] data) {
        boolean found = false;
        double lowest = 0;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (!found || data[row][col] < lowest) {
                    lowest = data[row][col];
                    found = true;
                }
            }
        }

        if (!found) {
            throw new IllegalArgumentException("No sales data available.");
        }

        return lowest;
    }
}
