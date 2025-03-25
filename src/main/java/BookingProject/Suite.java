package BookingProject;

public class Suite implements Room{

    private int numberOfGuests = 3;
    private int numberOfRooms = 3;
    private int avilableRoomsCount = 3;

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
