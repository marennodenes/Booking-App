package BookingProject;

import java.time.LocalDate;
import java.util.ArrayList;

public class BookRoom {
    private Room typeOfRoom; 
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfGuests;
    private String phoneNumber;

    private ArrayList<Object> newBooking = new ArrayList<>();
    private static BookingSystem bookingSystem = new BookingSystem();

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
        if (phoneNumber.startsWith("4") || phoneNumber.startsWith("9")) {
            throw new IllegalArgumentException("Nummeret må starte med 4 eller 9");
        }

        return true;
    }

    // finner ut hvilket rom som passer for bestillingen mtp. antall gjester
    public void findRoom() {
        if (this.numberOfGuests == 1) {
            this.typeOfRoom = new SingleRoom();
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }

        else if (this.numberOfGuests > 1 && this.numberOfGuests >= 3) {
            this.typeOfRoom = new DoubleRoom();
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }

        else if (this.numberOfGuests > 3 && this.numberOfGuests <= 6) {
            this.typeOfRoom = new Suite();
            if (this.typeOfRoom.avilableRoomsCount() > 0) {
                this.typeOfRoom.selectedRoom();
            }
        }

        throw new IllegalArgumentException("For mange personer for én bestilling. Del opp bestillingen.");
    } 
    }

    // adder bookingen i BookingSystem
    public void addNewBooking() {
        newBooking.add(this.name);
        newBooking.add(this.startDate);
        newBooking.add(this.endDate);
        newBooking.add(this.numberOfGuests);
        newBooking.add(this.phoneNumber);
        newBooking.add(this.typeOfRoom);

        bookingSystem.addBooking(newBooking);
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

}
