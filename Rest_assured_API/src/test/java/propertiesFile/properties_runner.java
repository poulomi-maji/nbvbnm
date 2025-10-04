package propertiesFile;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class properties_runner {
	@Test
	public void property() throws IOException {
		fetch_the_property fp = new fetch_the_property();
		String url = fp.get_property("baseURL");
		String r_endPoint = fp.get_property("register_endpoint");
		
		String random = RandomStringUtils.randomAlphanumeric(5);
		String r_email = random + "@gmail.com";
		
		RestAssured.given().relaxedHTTPSValidation()
		.body("{\r\n"
				+ "  \"city\": \"Bejing\",\r\n"
				+ "  \"country\": \"China\",\r\n"
				+ "  \"email\": \""+r_email+"\",\r\n"
				+ "  \"firstName\": \"Moon\",\r\n"
				+ "  \"gender\": \"FEMALE\",\r\n"
				+ "  \"lastName\": \"poiuyt\",\r\n"
				+ "  \"password\": \"polo@007\",\r\n"
				+ "  \"phone\": 9035679236,\r\n"
				+ "  \"state\": \"Wert\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType("application/json")
		.when().post(url+r_endPoint).then().log().all();
		
	}

}
