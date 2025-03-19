package BookingProject;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class BookingSystem {

    protected ArrayList<ArrayList<Object>> bookings = new ArrayList<>(); //2D liste med bookings

    public void addBooking(ArrayList<Object> booking){ //legger til booking i futurebookings

        checkDate();
        bookings.add(booking);
    }

    public void checkDate(){ //Bruker når man henter på fil

        LocalDate today = LocalDate.now();

        Iterator<ArrayList<Object>> iterator = bookings.iterator(); //itererer over futurebookings

        while (iterator.hasNext()) {

            ArrayList<Object> list = iterator.next();
            LocalDate endDate = (LocalDate) list.get(2);
   
            if (endDate.isBefore(today)) {
                System.out.println("Bestilling " + list 
                + " er fjernet fra kommende bookinger nå lagt til i gamle bestillinger");
                bookings.remove(list); 
            }

        }
    }

    public ArrayList<ArrayList<Object>> getBookings() {
        System.out.println(bookings);
        return bookings;
    }

    public void writeToFile(BookingFile file){

        try (Workbook workbook = new XSSFWorkbook()) {
            XSSFSheet sheet = (XSSFSheet) workbook.createSheet("FutureBookings");

            checkDate();
            file.writeSheetData(sheet, bookings);

            try (FileOutputStream fileOut = new FileOutputStream("Bookings.xlsx")) {
                workbook.write(fileOut);
                System.out.println("Excel file written successfully!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        LocalDate startDate = LocalDate.of(2025, 10, 18);
        LocalDate endDate = LocalDate.of(2025, 10, 20);
        BookingSystem system = new BookingSystem();
        
        BookRoom booking1 = new BookRoom("Helene", startDate, endDate,1 , "94839347");
        booking1.findRoom();
        booking1.addNewBooking(system);

        BookRoom booking2 = new BookRoom("Maren", startDate, endDate,1 , "98512345");
        booking2.findRoom();
        booking2.addNewBooking(system);

        BookRoom booking3 = new BookRoom("Karoline", startDate, endDate,2 , "98512345");
        booking3.findRoom();
        booking3.addNewBooking(system);

        BookingFile file = new BookingFile();
        system.writeToFile(file);

        file.readFromFile("Bookings.xlsx");
        
    }
    
}
