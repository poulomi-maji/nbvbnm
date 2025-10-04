package ShopperStack;

import org.apache.commons.lang3.RandomStringUtils;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO.De_serialization_admin_main_POJO;
import POJO.serilization_admin_POJO;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class admin_runner {
	
	
	@Test
	public void Admin() throws JsonProcessingException {
		String ran = RandomStringUtils.randomAlphanumeric(5);
		String r_email = ran + "@gmail.com";
		
		serilization_admin_POJO sp = new serilization_admin_POJO();
		sp.setCity("Kolkata");
		sp.setCountry("India");
		sp.setDob("2000-01-01");
		sp.setEmail(r_email);
		sp.setFirstName("Poulomi");
		sp.setGender("FEMALE");
		sp.setLastName("M");
		sp.setPassword("polo007");
		sp.setPhone("9876543210");
		sp.setRole("ADMIN");
		sp.setState("West Bengal");
		sp.setStatus("ACTIVE");
		
	
	
	ObjectMapper ob = new ObjectMapper();
	//serialization
	String json_body = ob.writerWithDefaultPrettyPrinter().writeValueAsString(sp);
	System.out.println(json_body);

	Response res = RestAssured.given().relaxedHTTPSValidation()
			.body(json_body).contentType("application/json")
			.when().post("https://www.shoppersstack.com/shopping/admin")
			.then().statusCode(201).time(Matchers.lessThanOrEqualTo(6000l)).statusLine("HTTP/1.1 201 ")
			.body("data.role",Matchers.equalTo("ADMIN"))
			.extract().response();
			 System.out.println(res.asPrettyString());		
			 
	//De-serialization
			 System.out.println(res.asPrettyString());
			 De_serialization_admin_main_POJO response_body = res.as(De_serialization_admin_main_POJO.class);
			 String msg = response_body.getMessage();
			 int shopperID = response_body.getData().getUserId();
			 int statuscode = response_body.getStatusCode();
			 System.out.println(msg);
			 System.out.println(shopperID);	
			 System.out.println(statuscode);
			
			 
		}
	
	
}
