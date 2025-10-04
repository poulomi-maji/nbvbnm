package RestFulBooker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Basic_POST {
	
	@Test(priority = 1)
	public void post() 
	{
		RestAssured.given()
		.body("{\r\n"
				+ "    \"firstname\" : \"Jimi\",\r\n"
				+ "    \"lastname\" : \"jami\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").
		when().post("https://restful-booker.herokuapp.com/booking").
		then().assertThat().statusCode(200).log().all();
	}
	
	
	@Test(dependsOnMethods  = "post")
	public void get()
	{
		RestAssured.given().pathParam("id", "3805").
		when().get("https://restful-booker.herokuapp.com/booking/{id}").
		then().assertThat().statusCode(200).log().all();
	}
	
	@Test(priority = 3)
	public void partialUpdate()
	{
		RestAssured.given().auth().preemptive().basic("admin", "password123") 
		.body("{\r\n"
				+ "    \"firstname\" : \"Jimmy\",\r\n"
				+ "    \"lastname\" : \"Jammy\"\r\n"
				+ "}").contentType("application/json").pathParam("id", "3805")
		.when().patch("https://restful-booker.herokuapp.com/booking/{id}").
		then().assertThat().statusCode(200).log().all();
	}

	@Test(priority = 4)
	public void update() {
		RestAssured.given().auth().preemptive().basic("admin", "password123")
		.body("{\r\n"
				+ "    \"firstname\" : \"Robinson\",\r\n"
				+ "    \"lastname\" : \"Crusho\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").pathParam("id", "3805")
		.when().put("https://restful-booker.herokuapp.com/booking/{id}").
		then().assertThat().statusCode(200).log().all();
		
	}
}
