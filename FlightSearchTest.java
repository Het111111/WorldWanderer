package flight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FlightSearchTest {
    private FlightSearch fs;

    @BeforeEach
    void setUp() {
        fs = new FlightSearch();
    }

    @Test
    void testTooManyPassengers() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", false, "economy", 5, 3, 3));
    }

    @Test
    void testValidPassengerCount() {
        assertTrue(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", false, "economy", 2, 2, 1));
    }

    @Test
    void testChildrenInEmergencyRow() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", true, "economy", 1, 1, 0));
    }

    @Test
    void testChildrenInFirstClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", false, "first", 1, 1, 0));
    }

    @Test
    void testInfantsInEmergencyRow() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", true, "economy", 1, 0, 1));
    }

    @Test
    void testInfantsInBusinessClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", false, "business", 1, 0, 1));
    }

    @Test
    void testTooManyChildren() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", false, "economy", 1, 3, 0));
    }

    @Test
    void testTooManyInfants() {
        assertFalse(fs.runFlightSearch("20/12/2025", "25/12/2025", "syd", "mel", false, "economy", 1, 0, 2));
    }

    @Test
    void testDepartureDateInPast() {
        assertFalse(fs.runFlightSearch("01/01/2020", "05/01/2020", "syd", "mel", false, "economy", 1, 0, 0));
    }

    @Test
    void testInvalidDateFormat() {
        assertFalse(fs.runFlightSearch("32/13/2025", "40/12/2025", "syd", "mel", false, "economy", 1, 0, 0));
    }

    @Test
    void testReturnBeforeDeparture() {
        assertFalse(fs.runFlightSearch("25/12/2025", "20/12/2025", "syd", "mel", false, "economy", 1, 0, 0));
    }

    @Test
    void testAllValid() {
        assertTrue(fs.runFlightSearch("20/12/2025", "25/12/2025", "mel", "pvg", false, "economy", 2, 2, 1));
    }
}
