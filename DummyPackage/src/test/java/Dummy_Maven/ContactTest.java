package Dummy_Maven;

import org.testng.annotations.Test;

public class ContactTest {
	@Test
	public void createcontactTest() {
		String URL = System.getProperty("url");
		String BROWSER = System.getProperty("browser");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(USERNAME);
		System.out.println("====execute createcontactTest====");
	}
	//mvn parameter-->mvn test -Durl=http://localhost:8888 -Dbrowser=edge -Dusername=admin -Dpassword=manager
	@Test
	public void modifycontactTest() {
		System.out.println("====execute modifycontactTest====");
	}


}
