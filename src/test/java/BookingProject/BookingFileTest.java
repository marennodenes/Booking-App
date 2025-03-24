package BookingProject;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookingFileTest {
    private BookingSystem bookingSystem;

    @BeforeEach
    public void setUp() {
        bookingSystem = new BookingSystem();
        File testFile = new File("testBookings.xlsx");
        // sjekker at filen er tom fra før av, for å sjekke at det ikke er igjen noe rester fra tidligere tester
        if (testFile.exists()) {
            testFile.delete();
        }
    }
    
    @Test
    public void writeToAndReadFromFileTest() {
        // legger til informasjon som skal brukes for testingen
        LocalDate startDateB1 = LocalDate.of(2025, 10, 18);
        LocalDate endDateB1 = LocalDate.of(2025, 10, 20);
        BookRoom booking1 = new BookRoom("Maren", startDateB1, endDateB1, 2, "42345678");
        booking1.findRoom();
        booking1.addNewBooking(bookingSystem);

        // bruker metoden openSystem() fra BookingSystem.java som håndterer både skriving til og lesing fra fil
        bookingSystem.openSystem();

        // les data fra fil og sjekk at den er riktig
        List<String> formattedData = bookingSystem.getFile().readFromFile();
        
        // sjekker at dataen er korrekt, hvis ikke skrives en mld
        assertTrue(formattedData.size() > 0, "Filinnholdet skal ikke være tomt."); // sjekker at filen ikke er tom
        // sjekker at filen innehodler "Maren" og rett datoer
        assertTrue(formattedData.get(0).contains("Maren"), "Dataen skal inneholde 'Maren'.");
        assertTrue(formattedData.get(0).contains("2025-10-18"), "Dataen skal inneholde '2025-10-18'.");
        assertTrue(formattedData.get(0).contains("2025-10-20"), "Dataen skal inneholde '2025-10-20'.");
    }

    @AfterAll
    public void tømTestfil() {
        // Slett testfilen etter hver test slik at den alltid starter tom
        File testFile = new File("testBookings.xlsx");
        if (testFile.exists()) {
            testFile.delete();
        }
    }
}
