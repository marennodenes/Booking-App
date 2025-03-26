package BookingProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.*;

import org.apache.poi.ss.usermodel.Cell;

public class BookingFile {


    public List<String> readFromFile(){ //leser fra fil og formaterer til tabell

        String filepath = "Bookings.xlsx";
        List<String> formattedData = new ArrayList<>();

        try (FileInputStream file = new FileInputStream(new File(filepath));
            XSSFWorkbook workbook = new XSSFWorkbook(file)) {

            XSSFSheet sheet = workbook.getSheetAt(0); //første side 
            boolean first = true;


            for (Row row : sheet) {  //iterere gjennom rader og kolonner
                List<String> rowData = new ArrayList<>();
                for (Cell cell : row){ // Iterate through columns
                    switch (cell.getCellType()) {
                        case STRING:
                            rowData.add(cell.toString());
                            break;
                        case NUMERIC:
                            rowData.add(cell.toString());
                            break;
                        case BOOLEAN:
                            rowData.add(cell.toString());
                            break;
                        default:
                            rowData.add("EMPTY");
                    }
                }
                System.out.println();

                if (rowData.size() >= 6) { 
                    formattedData.add(String.format("%-12s %-12s %-12s %-18s %-12s %-15s",
                        rowData.get(0), rowData.get(1), rowData.get(2), rowData.get(3), rowData.get(4), rowData.get(5)));
                }
                if (first){
                    formattedData.add("---------------------------------------------------------------------------------");
                    first = false;
                }
            }
            for (String line : formattedData) {

                System.out.println(line);
                
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return formattedData;
    }


    public void writeSheetData(String filePath, ArrayList<ArrayList<Object>> bookingList) {
        File file = new File(filePath);
        XSSFWorkbook workbook;
        XSSFSheet sheet;

        try {
            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
                fis.close();
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Bookings");
            }

            int lastRowNum = sheet.getLastRowNum();
            if (lastRowNum == 0 || sheet.getRow(0) == null || !isHeaderRow(sheet.getRow(0))) {
                // Legg til header hvis filen er tom eller første rad ikke er header
                Row headerRow = sheet.createRow(0);
                String[] headers = {"Name", "StartDate", "EndDate", "Number of Guests", "PhoneNumber", "Room type"};
                for (int i = 0; i < headers.length; i++) {
                    headerRow.createCell(i).setCellValue(headers[i]);
                }
                lastRowNum = 0; // Start å skrive data fra rad 1
                System.out.println("Header lagt til."); // Sjekk om header legges til
            }

            for (ArrayList<Object> booking : bookingList) {
                System.out.println("Skriver booking: " + booking); // Sjekk booking-data
                Row row = sheet.createRow(++lastRowNum);
                for (int i = 0; i < booking.size(); i++) {
                    Object value = booking.get(i);
                    if (value != null) { // Sjekk for null-verdier
                        if (value instanceof LocalDateTime) {
                            row.createCell(i).setCellValue(value.toString());
                        } else {
                            row.createCell(i).setCellValue(value.toString());
                        }
                    } else {
                        row.createCell(i).setCellValue(""); // Skriv en tom streng hvis verdien er null
                    }
                }
            }

            FileOutputStream fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();
            workbook.close();

            System.out.println("Excel file written successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Hjelpemetode for å sjekke om en rad er en header-rad
    private boolean isHeaderRow(Row row) {
        if (row == null) {
            return false;
        }
        String[] headers = {"Name", "StartDate", "EndDate", "Number of Guests", "PhoneNumber", "Room type"};
        for (int i = 0; i < headers.length; i++) {
            if (row.getCell(i) == null || !row.getCell(i).getStringCellValue().equals(headers[i])) {
                return false;
            }
        }
        return true;
    }

    public void clearFile(String filePath) {
        File file = new File(filePath);
        XSSFWorkbook workbook;
        XSSFSheet sheet;

        try {
            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
                fis.close();

                // Slett alle rader unntatt headeren
                int rowCount = sheet.getLastRowNum();
                for (int i = rowCount; i > 0; i--) {
                    Row row = sheet.getRow(i);
                    if (row != null) {
                        sheet.removeRow(row);
                    }
                }

                // Skriv filen
                FileOutputStream fos = new FileOutputStream(filePath);
                workbook.write(fos);
                fos.close();
                workbook.close();

                System.out.println("Excel-filen ble tømt.");
            } else {
                System.out.println("Excel-filen finnes ikke.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

