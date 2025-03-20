package BookingProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.*;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;

public class BookingFile {

    // public void readFromFile(String filename) {

    //     boolean hasChanges = false;

    //     try (FileInputStream fis = new FileInputStream(new File(filename));
    //             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

    //         XSSFSheet sheet = workbook.getSheetAt(0); // første side

    //         // Itererer gjennom rader
    //         Iterator<Row> rowIt = sheet.iterator();
    //         while (rowIt.hasNext()) {
    //             Row row = rowIt.next();

    //             // Itererer gjennom celler i en rad
    //             Iterator<Cell> cellIterator = row.cellIterator();
    //             while (cellIterator.hasNext()) {
    //                 Cell cell = cellIterator.next();

    //                     if (cell != null && cell.getColumnIndex() == 2) {

                            


    //                         System.out.println(cell + " test");
    //                         LocalDateTime dato = cell.getDateCellValue().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime();
    
    //                         if (dato.isBefore(LocalDateTime.now())) {
    //                             sheet.removeRow(row);
    //                             hasChanges = true;
    //                         }
    //                     }
    
    //                 }

                    
    //                 System.out.print(cell.toString() + " ; ");
    //             }
    //             System.out.println(); // Ny linje etter hver rad
    //         }

    //         if (hasChanges) {
    //             try (FileOutputStream fos = new FileOutputStream(filename)){
    //                 workbook.write(fos);
    //             }
    //             System.out.println("Oppdatering fullført, gamle rader er fjernet");
                
    //         }
    //         else{
    //             System.out.println("Ingen endringer ble gjort");
    //         }

    //     } catch (IOException e) {
    //         System.out.println("Feil ved lesing av fil: " + e.getMessage()); // Feilhåndtering
    //     }
    // }

    public List<String> readFromFile(){

        String filepath = "Bookings.xlsx";
        List<String> formattedData = new ArrayList<>();

        try (FileInputStream file = new FileInputStream(new File(filepath));
            XSSFWorkbook workbook = new XSSFWorkbook(file)) {

            XSSFSheet sheet = workbook.getSheetAt(0); // Read first sheet
            boolean first = true;


            for (Row row : sheet) {  // Iterate through rows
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


    public void writeSheetData(XSSFSheet sheet, ArrayList<ArrayList<Object>> bookingList){

        String[] headers = {"Name", "StartDate", "EndDate", "Number of Guests", "PhoneNumber", "Room type"};

            // Create header row
            Row headerRow = sheet.createRow(0);
            for (int colIndex = 0; colIndex < headers.length; colIndex++) {
                Cell cell = headerRow.createCell(colIndex);
                cell.setCellValue(headers[colIndex]);
            }

            //Iterere gjennom rows and columns
            for (int rowIndex = 0; rowIndex < bookingList.size(); rowIndex++) {

                Row row = sheet.createRow(rowIndex+1);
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
                        cell.setCellValue(value instanceof LocalDateTime);
                    } else if (value != null) {
                        cell.setCellValue(value.toString()); // Default til String
                    }
                }
            }

    }

}

