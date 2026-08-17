package rahulshettyacademy.Data;

import static org.apache.commons.io.FileUtils.readFileToString;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException
	{
	
	
	//read json to String 
	String jsonContent = readFileToString(new File("C:\\Users\\Vaishnavi\\Automation Eclipse Selinium with Java\\SeleniumFrameworkExample\\src\\test\\java\\rahulshettyacademy\\Data\\PurchaseOrder.json"),StandardCharsets.UTF_8);
	//String to HashMap Jackson Databind
	
	ObjectMapper mapper = new ObjectMapper();
	List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		
	});
	
	return data;
			
	}
}
