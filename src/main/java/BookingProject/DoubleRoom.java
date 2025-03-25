package BookingProject;

public class DoubleRoom implements Room{

    private int numberOfGuests = 2;
    private int numberOfRooms = 20;
    private int avilableRoomsCount = 20;

    @Override
    public int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @Override
    public int getNumberOfRooms() {
        return this.numberOfRooms;
    }

    @Override
    public int avilableRoomsCount() {
        return this.avilableRoomsCount;
    }

    @Override
    public void selectedRoom() {
        avilableRoomsCount --;
    }

    @Override
    public void setNumberofRooms(int number) {
        this.numberOfRooms = number;
        this.avilableRoomsCount = number;
    }

    
}
