import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WorkerTest {

    private Worker worker;

    @BeforeEach
    void setUp() {
        // Arrange: create a Worker with $20/hour
        worker = new Worker("John", "Doe", "123", "Mr", 1990, 20);
    }

    @Test
    void testCalculateWeeklyPayRegularHours() {
        // Act
        double weeklyPay = worker.calculateWeeklyPay(35); // 35 hours

        // Assert
        assertEquals(700, weeklyPay); // 35 * 20
    }

    @Test
    void testCalculateWeeklyPayOvertimeHours() {
        // Act
        double weeklyPay = worker.calculateWeeklyPay(45); // 45 hours (5 OT)

        // Assert
        // 40*20 + 5*20*1.5 = 950
        assertEquals(950, weeklyPay);
    }

    @Test
    void testDisplayWeeklyPayRegularHours() {
        // Capture console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Act
        worker.displayWeeklyPay(35); // 35 hours → no overtime

        // Restore System.out
        System.setOut(originalOut);

        String output = outContent.toString();

        // Assert key parts of the printed table
        assertTrue(output.contains("Worker: Mr John Doe"));
        assertTrue(output.contains("Regular"));
        assertTrue(output.contains("Overtime"));
        assertTrue(output.contains("TOTAL"));
        assertTrue(output.contains("700")); // regular pay total
        assertTrue(output.contains("0"));   // overtime hours/pay
    }

    @Test
    void testDisplayWeeklyPayOvertimeHours() {
        // Capture console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Act
        worker.displayWeeklyPay(45); // 45 hours → includes overtime

        // Restore System.out
        System.setOut(originalOut);

        String output = outContent.toString();

        // Assert key parts of the printed table
        assertTrue(output.contains("Worker: Mr John Doe"));
        assertTrue(output.contains("Regular"));
        assertTrue(output.contains("Overtime"));
        assertTrue(output.contains("TOTAL"));
        assertTrue(output.contains("800.00")); // 40*20 regular pay
        assertTrue(output.contains("150.00")); // 5*20*1.5 overtime pay
        assertTrue(output.contains("950.00")); // total weekly pay
    }
}