package ShopperStack;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO.DeSerialize_shopper_main_POJO;
import POJO.Deserialize_shopper_POJO;
import POJO.ShopperProfilePOJO;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RunnerShopperProfile {	
	
	@Test
	public void register() throws JsonProcessingException {
		
	    String random = RandomStringUtils.randomAlphanumeric(6);
		String r_email = random+"@gmail.com";
		
		ShopperProfilePOJO sp = new ShopperProfilePOJO();
		sp.setCity("Bengalore");
		sp.setCountry("India");
		sp.setEmail(r_email);
		sp.setFirstName("Mala");
		sp.setGender("FEMALE");
		sp.setLastName("Maji");
		sp.setPassword("Admin098");
		sp.setPhone("9876567657");
		sp.setState("WB");
		sp.setZoneId("ALPHA");
		
		ObjectMapper ob = new ObjectMapper();
		//serialization
		String json_body = ob.writerWithDefaultPrettyPrinter().writeValueAsString(sp);
		System.out.println(json_body);
		
		//execution
		Response res = RestAssured.given().relaxedHTTPSValidation()
		.body(json_body).contentType("application/json")
		.when().post("https://www.shoppersstack.com/shopping/shoppers")
		.then().statusCode(201).extract().response();
		System.out.println(res.asPrettyString());
		
		//De-serialization
		System.out.println(res.asPrettyString());
		DeSerialize_shopper_main_POJO response_body = res.as(DeSerialize_shopper_main_POJO.class);
		String msg = response_body.getMessage();
		int shopperID = response_body.getData().getUserId();
		System.out.println(msg);
		System.out.println(shopperID);
	}

}
