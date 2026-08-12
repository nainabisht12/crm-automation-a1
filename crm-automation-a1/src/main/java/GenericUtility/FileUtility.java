package GenericUtility;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class FileUtility {

	public static String getDataFromPropertiesFile(String key) throws IOException
	{
	  FileInputStream fis= new FileInputStream("./src/test/resources/commondata.properties");
			
	  Properties pObj= new Properties();
	  pObj.load(fis);
	
	  String value =pObj.getProperty(key);
	  
	  return value;
	}
	public static String getDataFromExcelFile(String sheetName, int rowIndex, int cellIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis= new FileInputStream("./src/test/resources/testScriptData.xlsx");
		
			Workbook wb= WorkbookFactory.create(fis);
	
			Sheet sh= wb.getSheet(sheetName);
		
			Row row = sh.getRow(rowIndex);
		
			Cell cell= row.getCell(cellIndex);
		
		    String value1= cell.getStringCellValue();
		    return value1;

	}
	public static String getDataFromJsonFile(String key) throws IOException, ParseException, org.json.simple.parser.ParseException {

        FileReader fr = new FileReader("./src/test/resources/commondata.json");

        JSONParser parser = new JSONParser();

        Object obj = parser.parse(fr);

        JSONObject jobj = (JSONObject) obj;

        return jobj.get(key).toString();
    }
}