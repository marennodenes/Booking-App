package BookingProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.*;

import org.apache.poi.ss.usermodel.Cell;

public class BookingFile {

    public void readFromFile(){

        try (FileInputStream fis = new FileInputStream(new File("Bookings.xlsx"));
        XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

       XSSFSheet sheet = workbook.getSheetAt(0); //første side

       // Itererer gjennom rader
       Iterator<Row> rowIt = sheet.iterator();
       while (rowIt.hasNext()) {
           Row row = rowIt.next();

           // Itererer gjennom celler i en rad
           Iterator<Cell> cellIterator = row.cellIterator();
           while (cellIterator.hasNext()) {
               Cell cell = cellIterator.next();
               System.out.print(cell.toString() + " ; ");
           }
           System.out.println(); // Ny linje etter hver rad
       }

   } catch (IOException e) {
       System.out.println("Feil ved lesing av fil: " + e.getMessage()); //Feilhåndtering
   }
}

    public void writeToFile(){

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet spreadsheet = workbook.createSheet("Bookings.xlsx");

        XSSFRow row;

        
    }
    
}
