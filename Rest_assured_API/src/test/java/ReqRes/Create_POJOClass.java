package ReqRes;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO.ReqresPOJO;
import io.restassured.RestAssured;

public class Create_POJOClass {
	@Test
	public void create() throws JsonProcessingException {
		ReqresPOJO rs = new ReqresPOJO();
		rs.setName("Poulomi");
		rs.setJob("Test Engineer");
		
		ObjectMapper obj = new ObjectMapper();
		String Json_body = obj.writerWithDefaultPrettyPrinter().writeValueAsString(rs);
		System.out.println(Json_body);
	
		RestAssured.given().headers("x-api-key","reqres-free-v1").body(Json_body).contentType("application/json")
		.when().post("https://reqres.in/api/users")
		.then().assertThat().statusCode(201).log().all();
	}
	

}
