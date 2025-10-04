package Utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Store_properties {
	
	@Test
	public void store(String path, String Key, String Value) throws IOException {
		FileOutputStream fos = new FileOutputStream(path,true);
		Properties p = new Properties();
		p.setProperty(Key, Value);
		p.store(fos, Value);
	}

}
