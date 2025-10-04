package ReqRes;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Create_and_get {
	@Test
	public void create() {
		RestAssured.given().header("x-api-key", "reqres-free-v1")
		.body("{\r\n"
				+ "    \"name\": \"morpheus\",\r\n"
				+ "    \"job\": \"leader\"\r\n"
				+ "}").contentType("application/json")
		.when().post("https://reqres.in/api/users")
		.then().assertThat().statusCode(201).log().all();
	}
	
	@Test
	public void listUser() {
		Response response = RestAssured.given().when().get("https://reqres.in/api/users?page=2")
		.then().assertThat().statusCode(200).extract().response();
		String response_body = response.asPrettyString();
		JsonPath jp = new JsonPath(response_body);
		String firstname = jp.getString("data[1].first_name");
		System.out.println(firstname);
	}

}
