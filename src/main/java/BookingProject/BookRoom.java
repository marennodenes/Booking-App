package BookingProject;

import java.util.Comparator;
import java.util.Date;

public class BookRoom implements Comparator<Room> {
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
}
