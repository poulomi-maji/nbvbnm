package Utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Get_Token {
	
	@Test
	public void token(String path, String Key, String Value) throws IOException {
		FileOutputStream fos = new FileOutputStream(path);
		Properties p = new Properties();
		p.setProperty(Key, Value);
		p.store(fos, Value);
	}

}
