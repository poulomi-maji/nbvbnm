package RestFulBooker;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;


public class Resgister_asShopper {
	String em;
	int ShopperId;
	String Token;
	@Test(priority = 0)
	public void Register() 
	{
		//generate random email
		String random = RandomStringUtils.randomAlphanumeric(4);
		String r_email = "Polo"+random+"@gmail.com";
		System.out.println(r_email);
		
		 Response response = RestAssured.given().relaxedHTTPSValidation()
		.body("{\r\n"
				+ "  \"city\": \"Kolkata\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \""+r_email+"\",\r\n"
				+ "  \"firstName\": \"pols\",\r\n"
				+ "  \"gender\": \"FEMALE\",\r\n"
				+ "  \"lastName\": \"M\",\r\n"
				+ "  \"password\": \"admin0987\",\r\n"
				+ "  \"phone\": 9875435789,\r\n"
				+ "  \"state\": \"WB\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType("application/json")
		.when().post("https://www.shoppersstack.com/shopping/shoppers")
		.then().assertThat().statusCode(201).extract().response();
		 
		 //fetch the response body
		String response_body = response.asPrettyString();
		System.out.println(response_body);
		
		//fetch the status code
		int status_code = response.statusCode();
		System.out.println(status_code);
		
		//fetch the status line
		String Line = response.statusLine();
		System.out.println(Line);
		
		//fetch the header
//		String header = response.header();
//		System.out.println(header);
		JsonPath jp = new JsonPath(response_body);
		em = jp.getString("data.email");
		//System.out.println(response_body);
		System.out.println("==Registered Successfully==");
	}
	
	@Test(priority = 1)
	public void login() {
		Response response = RestAssured.given().relaxedHTTPSValidation()
		.body("{\r\n"
				+ "  \"email\": \""+em+"\",\r\n"
				+ "  \"password\": \"admin0987\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}").contentType("application/json")
		.when().post("https://www.shoppersstack.com/shopping/users/login")
		.then().assertThat().statusCode(200).extract().response();
		JsonPath jp = new JsonPath(response.asPrettyString());
		ShopperId = jp.getInt("data.userId");
		Token=jp.getString("data.jwtToken");
		System.out.println("==Successfully Logged in==");
		
	}
	
	@Test(priority = 2)
	public void fetchtheData() {
		
		RestAssured.given().relaxedHTTPSValidation().auth().oauth2(Token)
		.pathParam("shopperId",ShopperId )
		.when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}")
		.then().assertThat().statusCode(200).log().all();
		System.out.println("==Fetch Successfully==");
		
	}

}
