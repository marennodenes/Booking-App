package BookingProject;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class BookingSystemTest {

    private BookingSystem system = new BookingSystem();
    private BookRoom booking = new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432");

    @Test
    public void testAddBooking(){

        booking.addNewBooking(system);
        assertEquals(1, system.getBookings().size());

    }

    
    
}
