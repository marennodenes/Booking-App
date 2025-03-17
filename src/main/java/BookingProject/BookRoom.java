package BookingProject;

import java.time.LocalDate;

public class BookRoom {
    private Room typeOfRoom; 
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfGuests;
    private String phoneNumber;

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

    // finner ut hvilket rom som passer for bestillingen
    public void findRoom() {
        if (this.numberOfGuests == 1) {
            this.typeOfRoom = new SingleRoom();
            if (this.typeOfRoom.getAvilableRoomsCount() > 0) {
                
            }
        }

        
    }

    // adder bookingen i BookingSystem ??
    public void addBooking() {
        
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
