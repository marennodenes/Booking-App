package BookingProject;

import java.time.LocalDate;

public class BookRoom {
    private Room typeOfRoom; 
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfGuests;
    private int phoneNumber;

    // konstruktør
    public BookRoom(String name, LocalDate startDate, LocalDate endDate, int numberOfGuests, int phoneNumber) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfGuests = numberOfGuests;
        this.phoneNumber = phoneNumber;
    }

    // finner ut hvilket rom som passer for bestillingen
    public void findRoom() {


        this.typeOfRoom = 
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

    public int getPhoneNumber() {
        return phoneNumber;
    }

}
