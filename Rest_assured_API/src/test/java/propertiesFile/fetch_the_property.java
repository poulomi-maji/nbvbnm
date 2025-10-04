package propertiesFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class fetch_the_property {
	
	@Test
	public String get_property(String Key) throws IOException {
	
	FileInputStream fis = new FileInputStream("./Data/RestAssured.properties");
	Properties prop = new Properties();
	prop.load(fis);
	String data = prop.getProperty(Key);
	return data;
	
//	System.out.println(url);
//	System.out.println(en);
//	System.out.println(ln);
	
	}
}
