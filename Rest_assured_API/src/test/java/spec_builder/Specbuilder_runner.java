package spec_builder;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Specbuilder_runner {
	@Test
	public void shopperstack()
	{
		String random = RandomStringUtils.randomAlphanumeric(5);
		String r_email = random+"@gmail.com";
		SpecBuilder sp = new SpecBuilder();
		RequestSpecification request = sp.request("{\r\n"
				+ "  \"city\": \"Bejing\",\r\n"
				+ "  \"country\": \"China\",\r\n"
				+ "  \"email\": \""+r_email+"\",\r\n"
				+ "  \"firstName\": \"arii\",\r\n"
				+ "  \"gender\": \"FEMALE\",\r\n"
				+ "  \"lastName\": \"poiuyt\",\r\n"
				+ "  \"password\": \"polo@007\",\r\n"
				+ "  \"phone\": 9035679236,\r\n"
				+ "  \"state\": \"Wert\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}", "application/json");
		
		ResponseSpecification response = sp.response(201, "HTTP/1.1 201 ", 9000l, "message", "Created", "server", "nginx");
		
		
		RestAssured.given().relaxedHTTPSValidation().spec(request)
		.when().post("https://www.shoppersstack.com/shopping/shoppers")
		.then().spec(response).log().all();
	}
	
	@Test
	public void login() {
		SpecBuilder s = new SpecBuilder();
		RequestSpecification request = s.request("{\r\n"
				+ "  \"email\": \"O4kOz@gmail.com\",\r\n"
				+ "  \"password\": \"polo@007\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}", "application/json");
		ResponseSpecification response = s.response(200, "HTTP/1.1 200 ", 4000l, "message", "OK", "Server", "nginx");
		
		
		
		RestAssured.given().relaxedHTTPSValidation().spec(request)
		.when().post("https://www.shoppersstack.com/shopping/users/login")
		.then().spec(response).log().all();
	}

}
