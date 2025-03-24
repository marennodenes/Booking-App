package BookingProject;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookingFileTest {
    private BookingFile bookingFile;

    @BeforeEach
    public void setUp() {
        bookingFile = new BookingFile();
        File testFile = new File("testBookings.xlsx");
        if (testFile.exists()) {
            testFile.delete();
        }
    }
    
    @Test
    public ... writeToFileTest() {
        // legger til informasjon som skal skrives til fil

    }

    @Test
    public ... readFromFileTest() {
        
    }
}
