package ddt_extra;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class GetDataFromJsonData {

	public static void main(String[] args) throws IOException, ParseException {
		
       //step 1> create the java rep object of the physical file
		FileReader fr= new FileReader("./src/test/resources/commondata.json");
		
		
		//step 2 parse it to java object
		JSONParser parser= new JSONParser();
		Object obj= parser.parse(fr);
		
		//step 3 downcast it to JSONObject
		JSONObject jobj= (JSONObject)obj;
		
		//step 4 by using get() and passing key get the value and covert to string
		   String browser= jobj.get("bro").toString();
//		   String url  = jobj.get("url").toString();
//		   String username= jobj.get("un").toString();
//		  String password= jobj.get("pwd").toString();
		

	}

}
