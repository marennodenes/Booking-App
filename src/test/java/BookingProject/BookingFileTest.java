package BookingProject;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookingFileTest {

    @Test
    public void writeToAndReadFromFileTest() {
        BookingSystem system = new BookingSystem();

        // legger til informasjon som skal brukes for testingen
        LocalDate startDateB1 = LocalDate.of(2025, 10, 18);
        LocalDate endDateB1 = LocalDate.of(2025, 10, 20);
        BookRoom booking1 = new BookRoom("Maren", startDateB1, endDateB1, 2, "42345678", system);
        booking1.findRoom();
        booking1.addNewBooking(system);

        // bruker metoden openSystem() fra BookingSystem.java som håndterer både skriving til og lesing fra fil
        system.openSystem();

        // les data fra fil og sjekk at den er riktig
        List<String> formattedData = system.getFile().readFromFile();
        
        // sjekker at dataen er korrekt, hvis ikke skrives en mld
        assertTrue(formattedData.size() > 0, "Filinnholdet skal ikke være tomt."); // sjekker at filen ikke er tom
        

        // Sjekker om "Maren" finnes i filen
        boolean containsMaren = formattedData.stream().anyMatch(line -> line.contains("Maren"));
        assertTrue(containsMaren, "Dataen skal inneholde 'Maren'.");

        // Sjekker om datoene finnes i filen
        boolean containsStartDate = formattedData.stream().anyMatch(line -> line.contains("2025-10-18"));
        assertTrue(containsStartDate, "Dataen skal inneholde '2025-10-18'.");

        boolean containsEndDate = formattedData.stream().anyMatch(line -> line.contains("2025-10-20"));
        assertTrue(containsEndDate, "Dataen skal inneholde '2025-10-20'.");
    }
}
