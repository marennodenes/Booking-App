package BookingProject;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookingSystemTest {

    private BookRoom booking;
    private BookingSystem system;

    @BeforeEach
    void setUp() {
        system = BookingSystem.getSystem(); // Use BookingSystem.getSystem() if it's a singleton
        booking = new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432", system);
    }

    @Test
    public void testAddBooking() {
        booking.addNewBooking(system);
        ArrayList<ArrayList<Object>> bookings = system.getBookings();
        assertEquals(1, bookings.size());
    }
}