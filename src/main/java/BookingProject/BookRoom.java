package BookingProject;

import java.util.Date;

public class BookRoom {
    private Room typeOfRoom; 
    private String name;
    private Date startDate;
    private Date endDate;
    private int numberOfGuests;
    private int phoneNumber;

    public BookRoom(String name, Date startDate, Date endDate, int numberOfGuests, int phoneNumber) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfGuests = numberOfGuests;
        this.phoneNumber = phoneNumber;
    }

    public String findRoom() {

    }

    public void addBooking() {
        
    }

    // getters
    public Room getTypeOfRoom() {
        return typeOfRoom;
    }

    public String getName() {
        return name;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

}
