package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;



public class Get_property {
	
	
	@Test
	public String getPropertyfile(String path ,String Key) throws IOException {
	FileInputStream fis = new FileInputStream(path);
	Properties p = new Properties();
	p.load(fis);
	String data = p.getProperty(Key);
	return data;
	}
}
