package BookingProject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class BookingSystem {

    private ArrayList<ArrayList<BookRoom>> bookings = new ArrayList<>();

    public void addBooking(ArrayList<BookRoom> booking){

        bookings.add(booking);

    }

    public boolean checkDate(){

        LocalDate today = LocalDate.now();

        Iterator<ArrayList<BookRoom>> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            ArrayList<BookRoom> list = iterator.next();
            LocalDate endDate = list.get(2).getEndDate();
            if (endDate.isBefore(today)) {
                iterator.remove(list);
            }

        }
    }
    
}
