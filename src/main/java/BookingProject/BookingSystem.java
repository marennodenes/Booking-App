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

    protected BookingFile file = new BookingFile();
    private Suite suite = new Suite();
    private DoubleRoom doubleRoom = new DoubleRoom();
    private SingleRoom singleRoom = new SingleRoom();
    protected ArrayList<ArrayList<Object>> bookings = new ArrayList<>(); //2D liste med bookings
    
    protected static BookingSystem system;

    public Suite getSuite() {
        return suite;
    }

    public DoubleRoom getDoubleRoom() {
        return doubleRoom;
    }

    public SingleRoom getSingleRoom() {
        return singleRoom;
    }

    public void addBooking(ArrayList<Object> booking){ //legger til booking i futurebookings

        bookings.add(booking);
        checkDate();
        writeToFile();
    }

    public void checkDate(){ //Bruker når man henter på fil

        LocalDate today = LocalDate.now();

        Iterator<ArrayList<Object>> iterator = bookings.iterator(); //itererer over futurebookings

        while (iterator.hasNext()) {

            ArrayList<Object> list = iterator.next();
            LocalDate endDate = (LocalDate) list.get(2);
   
            if (endDate.isBefore(today)) {
                System.out.println("Bestillingen: " + list + " har gått ut på dato og er slettet fra lister");
                iterator.remove(); 
            }

        }
    }

    public ArrayList<ArrayList<Object>> getBookings() {
        System.out.println(bookings);
        return bookings;
    }

    public void writeToFile(){

        try (Workbook workbook = new XSSFWorkbook()) {
            XSSFSheet sheet = (XSSFSheet) workbook.createSheet("FutureBookings");

            checkDate();
            getFile().writeSheetData(sheet, bookings);

            try (FileOutputStream fileOut = new FileOutputStream("Bookings.xlsx")) {
                workbook.write(fileOut);
                System.out.println("Excel file written successfully!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static BookingSystem getSystem(){
        if (system == null) {

            system = new BookingSystem();
            
        }
        return system;
    }

    public void openSystem(){
        this.writeToFile();
        getFile().readFromFile();
    }

    public BookingFile getFile(){
        return this.file;
    }

    public static void main(String[] args) {

        BookingSystem system = BookingSystem.getSystem();
        
        LocalDate startDateB1 = LocalDate.of(2025, 10, 18);
        LocalDate endDateB1 = LocalDate.of(2025, 10, 20);
        BookRoom booking1 = new BookRoom("Helene", startDateB1, endDateB1,1 , "94839347",system);
        booking1.findRoom();
        booking1.addNewBooking(system);

        system.openSystem();

        LocalDate startDateB2 = LocalDate.of(2025, 1, 12);
        LocalDate endDateB2 = LocalDate.of(2025, 1, 14);
        BookRoom booking3 = new BookRoom("Karoline", startDateB2, endDateB2,3 , "98512345",system);
        booking3.findRoom();
        booking3.addNewBooking(system);

        system.openSystem();

        LocalDate startDateB3 = LocalDate.of(2025, 12, 12);
        LocalDate endDateB3 = LocalDate.of(2025, 12, 14);
        BookRoom booking2 = new BookRoom("Maren", startDateB3, endDateB3,6 , "98512345",system);
        booking2.findRoom();
        booking2.addNewBooking(system);

        LocalDate startDateB4 = LocalDate.of(2025, 12, 12);
        LocalDate endDateB4 = LocalDate.of(2025, 12, 14);
        BookRoom booking4 = new BookRoom("Brede", startDateB4, endDateB4,2 , "98512345",system);
        booking4.findRoom();
        booking4.addNewBooking(system);

        LocalDate startDateB5 = LocalDate.of(2025, 12, 12);
        LocalDate endDateB5 = LocalDate.of(2025, 12, 14);
        BookRoom booking5 = new BookRoom("Sasha", startDateB5, endDateB5,2 , "98512345",system);
        booking5.findRoom();
        booking5.addNewBooking(system);

        LocalDate startDateB6 = LocalDate.of(2025, 12, 12);
        LocalDate endDateB6 = LocalDate.of(2025, 12, 14);
        BookRoom booking6 = new BookRoom("Harald", startDateB6, endDateB6,2 , "98512345",system);
        booking6.findRoom();
        booking6.addNewBooking(system);

        LocalDate startDateB7 = LocalDate.of(2025, 12, 12);
        LocalDate endDateB7 = LocalDate.of(2025, 12, 14);
        BookRoom booking7 = new BookRoom("Marie", startDateB7, endDateB7,2 , "98512345",system);
        booking7.findRoom();
        booking7.addNewBooking(system);

        
        
    }
    
}
