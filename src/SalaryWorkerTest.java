import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class SalaryWorkerTest {


    SalaryWorker salaryWorker;

    @BeforeEach
    void setUp() {
        // Sample person
        salaryWorker = new SalaryWorker("John", "Doe", "123456", "Mr.",
                1990,21,41000);
    }
    @Test
    void calculateWeeklyPay() {
        salaryWorker = new SalaryWorker("John", "Doe", "123456", "Mr.",
                1990,21,52000);

        assertEquals(1000,salaryWorker.calculateWeeklyPay(21));

    }

    @Test
    void displayWeeklyPay() {

        SalaryWorker worker = new SalaryWorker("John", "Doe", "123", "Mr", 1990, 20, 52000);

        // Capture console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Act: call the method that prints
        worker.displayWeeklyPay(45); // hoursWorked parameter is ignored in SalaryWorker

        // Restore original System.out
        System.setOut(originalOut);

        // Convert output to string
        String output = outContent.toString();

        // Assert: check if output contains key parts of your table
        assertTrue(output.contains("Salary Worker: Mr John Doe"));
        assertTrue(output.contains("Annual Salary"));
        assertTrue(output.contains("Weekly Pay"));
        assertTrue(output.contains("TOTAL PAY THIS WEEK"));

    }

    @Test
    void toCSV() {
        salaryWorker = new SalaryWorker("John", "Doe", "123456", "Mr.",
                1990,21,52000);

        assertEquals(1000,salaryWorker.calculateWeeklyPay(21));
    }

    @Test
    void toJSON() {
    }

    @Test
    void toXML() {
    }
}