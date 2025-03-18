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

    private ArrayList<ArrayList<Object>> olderbookings = new ArrayList<>(); //2D liste med bookings
    private ArrayList<ArrayList<Object>> futurebookings = new ArrayList<>(); //2D liste med bookings

    private BookingFile file;


    public BookingSystem(BookingFile file) {
        this.file = file;
    }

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

    public ArrayList<ArrayList<Object>> getOlderbookings() {
        return olderbookings;
    }

    public ArrayList<ArrayList<Object>> getFuturebookings() {
        if (futurebookings.isEmpty()) {
            System.out.println("NOOO");
            
        }
        System.out.println(futurebookings);
        return futurebookings;
    }

    public void writeToFile(){

        try (Workbook workbook = new XSSFWorkbook()) {
            XSSFSheet futureSheet = (XSSFSheet) workbook.createSheet("FutureBookings");
            XSSFSheet olderSheet = (XSSFSheet) workbook.createSheet("OlderBookings");

            file.writeSheetData(futureSheet, futurebookings);
            file.writeSheetData(olderSheet, olderbookings);

            try (FileOutputStream fileOut = new FileOutputStream("Bookings.xlsx")) {
                workbook.write(fileOut);
                System.out.println("Excel file written successfully!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        LocalDate startDate = LocalDate.of(2024, 3, 18);
        LocalDate endDate = LocalDate.of(2024, 3, 20);
        
        BookRoom booking1 = new BookRoom("Helene", startDate, endDate,1 , "94839347");
        booking1.findRoom();
        booking1.addNewBooking();

        BookingFile file = new BookingFile();

        BookingSystem system = new BookingSystem(file);

        System.out.println(system.getFuturebookings());
        system.getOlderbookings();
        system.getFuturebookings();
    }
    
}
