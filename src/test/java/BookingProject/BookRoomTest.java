package BookingProject;

import static org.junit.jupiter.api.Assertions.*;

import java.text.DateFormat.Field;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BookRoomTest {

    private BookRoom booking;

    @BeforeEach
    void setUp() {
        booking = new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432");
    }


    @Test
	@DisplayName("Private fields")
	public void testPrivateFields() {
		TestHelper.checkIfFieldsPrivate(BookRoom.class);
	}

    @Test
    public void testConstructor(){
        assertThrows(IllegalArgumentException.class, () -> new BookRoom(null, LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432"));
        assertThrows(IllegalArgumentException.class, () -> new BookRoom("Test Name", null, LocalDate.now().plusDays(3), 2, "98765432"));
        assertThrows(IllegalArgumentException.class, () -> new BookRoom("Test Name", LocalDate.now(), null, 2, "98765432"));
        assertThrows(IllegalArgumentException.class, () -> new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3),2, null));
    }

    @Test
    public void checkPhoneNumber(){

        assertThrows(IllegalArgumentException.class, () -> new BookRoom("Test Name", null, LocalDate.now().plusDays(3), 2, "9876888895432"));
        assertEquals("98765432", booking.getPhoneNumber());
        assertThrows(IllegalArgumentException.class, () -> new BookRoom("Test Name", null, LocalDate.now().plusDays(3), 2, "34567890"));

    }

    @Test
    public void testFindRoom(){

        //Test 1 guest gives single room
        booking.setNumberOfGuests(1);
        booking.findRoom();
        assertEquals(booking.getTypeOfRoom() instanceof SingleRoom, booking.getTypeOfRoom());

        //Test that 2 guest gives double room
        booking.setNumberOfGuests(2);
        booking.findRoom();
        assertEquals(booking.getTypeOfRoom() instanceof DoubleRoom, booking.getTypeOfRoom());

        //Test that 3 guest gives suite
        booking.setNumberOfGuests(3);
        booking.findRoom();
        assertEquals(booking.getTypeOfRoom() instanceof Suite, booking.getTypeOfRoom());

        //Kunne testet at det ble tildelt et annet rom hvis det ikke var ledige rom, men da måtte vi skrevet dette inn 19 ganger
    }

    
}
