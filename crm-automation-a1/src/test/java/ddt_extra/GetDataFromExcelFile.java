package ddt_extra;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataFromExcelFile {

	public static void main(String[] args) throws  IOException {
		 //step 1> create the java rep object of the physical file
		FileInputStream fis= new FileInputStream("./src/test/resources/testScriptData.xlsx");
		
       //step 2>get the access of workbook
		Workbook wb= WorkbookFactory.create(fis);
	
		//step 3> get the access of sheet
		Sheet sh= wb.getSheet("org");
		
		//step 4> get the access of row
		Row row = sh.getRow(0);
		
		//step 5> get the access of cell
		Cell cell= row.getCell(0);
		
		//step 6> get the value
	    String Value1= wb.getSheet("org").getRow(1).getCell(2).getStringCellValue()+System.currentTimeMillis()/100;
		String Value2= wb.getSheet("org").getRow(0).getCell(0).getStringCellValue()+System.currentTimeMillis()/100;
		String Value3= wb.getSheet("org").getRow(3).getCell(0).getStringCellValue()+System.currentTimeMillis()/100;
		System.out.println(Value1);
		System.out.println(Value2);
		System.out.println(Value3);
		
		
		 //step 7> dont forget to close the workbook
		wb.close();
		
		
		
		
		
		
	}

}
