package BookingProject;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BookRoomTest {

    @Test
    public void testConstructor(){
        BookRoom booking;

        booking = new BookRoom(null, null, null, 0, null);
    }
    
}
