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
    private BookingSystem system = BookingSystem.getSystem();

    private ArrayList<Object> newBooking = new ArrayList<>();

    // konstruktør
    public BookRoom(String name, LocalDate startDate, LocalDate endDate, int numberOfGuests, String phoneNumber, BookingSystem system) {

        if (name.equals(null)|| startDate.equals(null) || endDate.equals(null) || numberOfGuests == 0|| phoneNumber.equals(null) || system.equals(null)) {

            throw new NullPointerException("You must fill in all of the information");
            
        }
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfGuests = numberOfGuests;

        checkPhoneNumber(phoneNumber);
        this.phoneNumber = phoneNumber;
        // this.system = BookingSystem.getSystem();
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
            this.typeOfRoom = system.getSingleRoom(); //her skjer det noe rart
            this.selectedRoom = "Single room";
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }
        else if (this.numberOfGuests > 1 && this.numberOfGuests <= 3) {
            this.typeOfRoom = system.getDoubleRoom();
            this.selectedRoom = "Double room";
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }

        else if (this.numberOfGuests > 3 && this.numberOfGuests <= 6) {
            this.typeOfRoom = system.getSuite();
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

    @Override
    public String toString() {
        return "Name: " + name + ", Start Date: " + startDate + ", End Date: " + endDate + 
               ", Number of Guests: " + numberOfGuests + ", Phone: " + phoneNumber;
    }


    public static void main(String[] args) {
        BookingSystem system = BookingSystem.getSystem();
        BookRoom booking = new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432",system);
        
        system.getSingleRoom().setNumberofRooms(2);
        booking.setNumberOfGuests(1);
        booking.findRoom();

        BookRoom booking1 = new BookRoom("Test Name", LocalDate.now(), LocalDate.now().plusDays(3), 2, "98765432",system);
        booking1.setNumberOfGuests(1);
        booking1.findRoom();
    }

}
