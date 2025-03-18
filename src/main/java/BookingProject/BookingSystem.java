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

    private BookingFile file = new BookingFile(); //Fil som dette hotellet sender ting til
    private static final String FILE_NAME = "Bookings.xlsx";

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

    public void readFromFile(){

    }


    
    
}
