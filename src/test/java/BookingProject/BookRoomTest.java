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

    
}
