package BookingProject;

import java.time.LocalDate;
import java.util.ArrayList;

public class BookRoom{
    private Room typeOfRoom; 
    private String selectedRoom;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfGuests;
    private String phoneNumber;
    private Suite suite = new Suite();
    private DoubleRoom doubleRoom = new DoubleRoom();
    private SingleRoom singleRoom = new SingleRoom();

    private ArrayList<Object> newBooking = new ArrayList<>();

    // konstruktør
    public BookRoom(String name, LocalDate startDate, LocalDate endDate, int numberOfGuests, String phoneNumber) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfGuests = numberOfGuests;

        checkPhoneNumber(phoneNumber);
        this.phoneNumber = phoneNumber;
    }

    private boolean checkPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() < 8 || phoneNumber.length() > 8) {
            throw new IllegalArgumentException("Telefonnummeret må inneholde 8 tall");
        }
        if (!(phoneNumber.startsWith("4") || phoneNumber.startsWith("9"))) {
            throw new IllegalArgumentException("Nummeret må starte med 4 eller 9");
        }

        return true;
    }

    // finner ut hvilket rom som passer for bestillingen mtp. antall gjester
    public void findRoom() {

        if (this.numberOfGuests == 1) {
            this.typeOfRoom = singleRoom;
            this.selectedRoom = "Single room";
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }
        else if (this.numberOfGuests > 1 && this.numberOfGuests <= 3) {
            this.typeOfRoom = doubleRoom;
            this.selectedRoom = "Double room";
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }

        else if (this.numberOfGuests > 3 && this.numberOfGuests <= 6) {
            this.typeOfRoom = suite;
            this.selectedRoom = "Suite";
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }

        else{
            throw new IllegalArgumentException("For mange personer for én bestilling. Del opp bestillingen.");
        }
    } 

    // adder bookingen i BookingSystem
    public void addNewBooking(BookingSystem system) {
        newBooking.add(this.name);
        newBooking.add(this.startDate);
        newBooking.add(this.endDate);
        newBooking.add(this.numberOfGuests);
        newBooking.add(this.phoneNumber);
        newBooking.add(this.selectedRoom);

        system.addBooking(newBooking);
    }
            // getters
    public Room getTypeOfRoom() {
        return typeOfRoom;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setTypeOfRoom(Room typeOfRoom) {
        this.typeOfRoom = typeOfRoom;
    }

    public void setSelectedRoom(String selectedRoom) {
        findRoom();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public void setPhoneNumber(String phoneNumber) {
        checkPhoneNumber(phoneNumber);
        this.phoneNumber = phoneNumber;
    }

    public SingleRoom getSingleRoom(){
        return this.singleRoom;
    }

    public DoubleRoom getDoubleRoom(){
        return this.doubleRoom;
    }

    public Suite getSuite(){
        return this.suite;
    }


    public static void main(String[] args) {
        BookRoom booking = new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432");
        
        booking.getSingleRoom().setNumberofRooms(1);
        booking.setNumberOfGuests(1);
        booking.findRoom();
    }

}
