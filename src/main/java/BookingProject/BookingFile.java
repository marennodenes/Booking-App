package BookingProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.*;


public class BookingFile {

    public static void main(String[] args) throws IOException{

        File excelFile = new File("Bookings.xlsx");
        FileInputStream fis = new FileInputStream(excelFile);

        //lager en XSSF workbook object

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet(fis);
        
    }
    
}
