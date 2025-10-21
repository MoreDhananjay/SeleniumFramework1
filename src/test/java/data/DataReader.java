package data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException 
	{
		//read Json to string
		String jsonContent =FileUtils.readFileToString(new File(System.getProperty("user.dir")+"/SeleniumFramework/src/test/java/data/PurchaseOrder.json"),StandardCharsets.UTF_8);
		//String to HashMap
		ObjectMapper mapper =  new ObjectMapper();
				
		TypeReference<List<HashMap<String, String>>> typeRef = 
                new TypeReference<List<HashMap<String, String>>>() {};
        List<HashMap<String, String>> data = mapper.readValue(jsonContent, typeRef);
		return data;
	}


}
