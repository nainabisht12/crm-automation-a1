package ddt_extra;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataFromExcelSauce {
	// Method to read login data from Excel
    public static String[][] getLoginData() throws IOException {

    	
        FileInputStream fis = new FileInputStream("./src/test/resources/SauceDemo.xlsx");

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sh = wb.getSheet("Log");

        // Get the last row number
        int rows = sh.getLastRowNum();

      //  Create a 2-D String array to store username and password
          String[][] data = new String[rows][2];
        
        
        //Read data from Excel
        for (int i = 1; i <= rows; i++) {
        	
        	// Read username from column 0
            data[i - 1][0] = sh.getRow(i).getCell(0).getStringCellValue(); //String usernsme
            

            // Read password from column 1
            data[i - 1][1] = sh.getRow(i).getCell(1).getStringCellValue();
        }

        wb.close();

        return data;
    }
}