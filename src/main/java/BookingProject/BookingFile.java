package BookingProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.*;

import org.apache.poi.ss.usermodel.Cell;

public class BookingFile {

    private static BookingSystem system = new BookingSystem();

    private ArrayList<ArrayList<Object>> futureBookings = system.getFuturebookings();
    private ArrayList<ArrayList<Object>> olderBookings = system.getOlderbookings();

    public void readFromFile(String filename) {

        try (FileInputStream fis = new FileInputStream(new File(filename));
                XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheetAt(0); // første side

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
            System.out.println("Feil ved lesing av fil: " + e.getMessage()); // Feilhåndtering
        }
    }

    public void writeSheetData(XSSFSheet sheet, ArrayList<ArrayList<Object>> bookingList){

        String[] headers = {"Name", "StartDate", "EndDate", "Number of Guests", "PhoneNumber"};

            // Create header row
            Row headerRow = sheet.createRow(0);
            for (int colIndex = 0; colIndex < headers.length; colIndex++) {
                Cell cell = headerRow.createCell(colIndex);
                cell.setCellValue(headers[colIndex]);
            }

            //Iterere gjennom rows and columns
            for (int rowIndex = 0; rowIndex < bookingList.size(); rowIndex++) {

                Row row = sheet.createRow(rowIndex);
                ArrayList<Object> rowData = bookingList.get(rowIndex);

                for (int colIndex = 0; colIndex < rowData.size(); colIndex++) {
                    Cell cell = row.createCell(colIndex);
                    Object value = rowData.get(colIndex);

                    if (value instanceof String) {
                        cell.setCellValue((String) value);
                    } else if (value instanceof Integer) {
                        cell.setCellValue((Integer) value);
                    } else if (value instanceof Double) {
                        cell.setCellValue((Double) value);
                    }else if (value instanceof LocalDateTime) {
                            cell.setCellValue((LocalDateTime) value);
                    } else if (value != null) {
                        cell.setCellValue(value.toString()); // Default til String
                    }
                }
            }

    }

    public static void main(String[] args) {

        LocalDate startDate = LocalDate.of(2024, 3, 18);
        LocalDate endDate = LocalDate.of(2024, 3, 20);
        
        BookRoom booking1 = new BookRoom("Helene", startDate, endDate,1 , "94839347");
        booking1.findRoom();
        booking1.addNewBooking();

        BookingSystem system = new BookingSystem();

        system.writeToFile();
    }

}