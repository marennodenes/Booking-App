package BookingProject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class BookingSystem {

    private ArrayList<ArrayList<Object>> olderbookings = new ArrayList<>(); //2D liste med bookings
    private ArrayList<ArrayList<Object>> futurebookings = new ArrayList<>(); //2D liste med bookings

    public void addBooking(ArrayList<Object> booking){ //legger til booking i futurebookings

        futurebookings.add(booking);
    }

    public void checkDate(){ //Bruker når man henter på fil

        LocalDate today = LocalDate.now();

        Iterator<ArrayList<Object>> iterator = futurebookings.iterator(); //itererer over futurebookings

        while (iterator.hasNext()) {

            ArrayList<Object> list = iterator.next();
            LocalDate endDate = (LocalDate) list.get(2);
   
            if (endDate.isBefore(today)) {
                System.out.println("Bestilling " + list 
                + " er fjernet fra kommende bookinger nå lagt til i gamle bestillinger");
                olderbookings.add(list);
                futurebookings.remove(list); 
            }

        }
    }
    
}
