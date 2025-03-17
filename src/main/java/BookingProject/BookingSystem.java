package BookingProject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class BookingSystem {

    private ArrayList<ArrayList<BookRoom>> olderbookings = new ArrayList<>(); //2D liste med bookings
    private ArrayList<ArrayList<BookRoom>> futurebookings = new ArrayList<>(); //2D liste med bookings

    public void addBooking(ArrayList<BookRoom> booking){

        checkDate();
        futurebookings.add(booking);

    }

    private void checkDate(){

        LocalDate today = LocalDate.now();

        Iterator<ArrayList<BookRoom>> iterator = futurebookings.iterator();

        while (iterator.hasNext()) {

            ArrayList<BookRoom> list = iterator.next();
            LocalDate endDate = list.get(2).getEndDate();
            if (endDate.isBefore(today)) {
                System.out.println("Bestilling " + list + " er fjernet fra kommende bookinger nå lagt til i gamle bestillinger");
                futurebookings.remove(list);
                olderbookings.add(list);
            }

        }
    }
    
}
