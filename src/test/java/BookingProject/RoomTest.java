package BookingProject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RoomTest {
    private SingleRoom singleRoom;

    @BeforeEach
    public void setUp() {
        singleRoom = new SingleRoom();
    }

    // sjekker at man får hentet variablene
    @Test
    public void getVariables() {
        assertEquals(1, singleRoom.getNumberOfGuests());
        assertEquals(20, singleRoom.getNumberOfRooms());
    }
    
    // selectedRoom, endrer i antallet på availibleRoomsCount
    @Test
    void testAvailibleRoomsCount() {
        // Første sjekk: tilgjengelige rom skal være 20
        assertEquals(20, singleRoom.avilableRoomsCount());

        // Nå velger vi et rom, som reduserer antallet tilgjengelige rom med 1
        singleRoom.selectedRoom();

        // Etter at et rom er valgt, skal antallet være 19
        assertEquals(19, singleRoom.avilableRoomsCount());
    }
}
