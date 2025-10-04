package API_Scripts;

import java.io.IOException;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import Generic.Spec_builder;
import POJO.login_serilize_POJO;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import Utils.Get_Token;
import Utils.Get_property;

public class Loggin_shopper_runner {
	
	@Test
	public void login() throws IOException {
		
		Get_property gp = new Get_property();
		String email = gp.getPropertyfile("./propertyFile/StoreProperty.properties", "emailId");
		String url = gp.getPropertyfile("./propertyFile/framework.properties", "baseUrl");
		String endpoints = gp.getPropertyfile("./propertyFile/framework.properties", "login_endpoint");
		String line = gp.getPropertyfile("./propertyFile/framework.properties", "Statusline_get");
		String content = gp.getPropertyfile("./propertyFile/framework.properties", "content_type1");
		
		login_serilize_POJO lp = new login_serilize_POJO();
		lp.setEmail(email);
		lp.setPassword("min@123");
		lp.setRole("SHOPPER");
		
		ObjectMapper obj = new ObjectMapper();
		String jsonBody = obj.writeValueAsString(lp);
		
		Spec_builder sp = new Spec_builder();
		RequestSpecification resquest = sp.request(jsonBody, content);
		ResponseSpecification response = sp.response(200, line, "message", "OK", content, "Server", "nginx", 4000l);
		
		Response res = RestAssured.given().relaxedHTTPSValidation().spec(resquest)
		.when().post(url+endpoints).then().spec(response).extract().response();
		
		JsonPath jp = new JsonPath(res.asPrettyString());
		String Token=jp.getString("data.jwtToken");
		
		Get_Token gt = new Get_Token();
		gt.token("./propertyFile/Token.properties", "Token", Token);
		
	}

}
