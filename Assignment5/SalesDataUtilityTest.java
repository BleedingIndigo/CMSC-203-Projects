
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalesDataUtilityTest {

    private final double[][] salesData = {
        {100.50, 200.75, 150.00},
        {80.00, 90.00},
        {220.10, 130.50, 300.00, 50.25}
    };

    @Test
    public void testGetTotal() {

        double result = SalesDataUtility.getTotal(salesData);

        assertEquals(1322.10, result, 0.001);
    }

    @Test
    public void testGetAverage() {

        double result = SalesDataUtility.getAverage(salesData);

        assertEquals(146.90, result, 0.001);
    }

    @Test
    public void testGetRowTotal() {

        double result =
                SalesDataUtility.getRowTotal(salesData, 0);

        assertEquals(451.25, result, 0.001);
    }

    @Test
    public void testGetColumnTotal() {

        double result =
                SalesDataUtility.getColumnTotal(salesData, 1);

        assertEquals(421.25, result, 0.001);
    }

    @Test
    public void testGetHighestInRow() {

        double result =
                SalesDataUtility.getHighestInRow(salesData, 2);

        assertEquals(300.00, result, 0.001);
    }

    @Test
    public void testGetLowestInRow() {

        double result =
                SalesDataUtility.getLowestInRow(salesData, 2);

        assertEquals(50.25, result, 0.001);
    }

    @Test
    public void testGetHighestInArray() {

        double result =
                SalesDataUtility.getHighestInArray(salesData);

        assertEquals(300.00, result, 0.001);
    }

    @Test
    public void testGetLowestInArray() {

        double result =
                SalesDataUtility.getLowestInArray(salesData);

        assertEquals(50.25, result, 0.001);
    }

    @Test
    public void testEmptySalesArray() {

        double[][] emptyData = {};

        assertEquals(0,
                SalesDataUtility.getTotal(emptyData), 0.001);

        assertEquals(0,
                SalesDataUtility.getAverage(emptyData), 0.001);
    }
}
