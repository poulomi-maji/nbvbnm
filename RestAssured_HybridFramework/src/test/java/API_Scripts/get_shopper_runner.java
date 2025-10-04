package API_Scripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Generic.Spec_builder;
import Utils.Get_property;
import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class get_shopper_runner {
	@Test
	public void get() throws IOException {
		Get_property gp = new Get_property();
		String token = gp.getPropertyfile("./propertyFile/Token.properties", "Token");
		String shopperId = gp.getPropertyfile("./propertyFile/StoreProperty.properties", "ShopperId");
		String url = gp.getPropertyfile("./propertyFile/framework.properties", "baseUrl");
		String endpoints = gp.getPropertyfile("./propertyFile/framework.properties", "register_endpoint");
		String content = gp.getPropertyfile("./propertyFile/framework.properties", "content_type1");
		String line = gp.getPropertyfile("./propertyFile/framework.properties", "Statusline_get");
		
		Spec_builder sp = new Spec_builder();
		ResponseSpecification response = sp.response(200, line, "message", "Success", content, "Server", "nginx", 5000l);
		
		RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).when().get(url+endpoints+"/"+shopperId)
		.then().spec(response).log().all();
		}

}
