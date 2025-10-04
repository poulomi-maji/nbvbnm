package propertiesFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class send_the_property {
	
	@Test
	public void send() throws IOException {
	
	FileOutputStream fos = new FileOutputStream("./Data/Restassured2.properties", true);
	Properties p = new Properties();
	p.setProperty("name", "Poulomi");
	p.setProperty("name2", "Arii");
	p.setProperty("name3", "asdfghjk");
	p.store(fos, "send the data");
	}
}
