package API_Scripts;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import Generic.Spec_builder;
import POJO.Register_serialize_POJO;
import POJO.login_serilize_POJO;
import Utils.Store_properties;
import Utils.Get_property;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Resgister_shopper_runner {
	
	@Test
	public void runnerClass() throws IOException {
	
	//1 Decleared the pojo class
	String r_email = RandomStringUtils.randomAlphanumeric(6)+"@gmail.com";
	Register_serialize_POJO rsp = new Register_serialize_POJO();
	rsp.setCity("Seoul");
	rsp.setCountry("South Korea");
	rsp.setEmail(r_email);
	rsp.setFirstName("Hyuk");
	rsp.setGender("MALE");
	rsp.setLastName("Min");
	rsp.setPassword("min@123");
	rsp.setPhone(9875456789l);
	rsp.setState("Hanguk");
	rsp.setZoneId("ALPHA");
	
	ObjectMapper obj = new ObjectMapper();
	String jsonBody = obj.writerWithDefaultPrettyPrinter().writeValueAsString(rsp);
	System.out.println(jsonBody);
	
	
	//2 fetch from property file
	Get_property putil = new Get_property();
	String baseurl = putil.getPropertyfile("./propertyFile/framework.properties","baseUrl");
	String r_endpoint = putil.getPropertyfile("./propertyFile/framework.properties","register_endpoint");
	String stautsline = putil.getPropertyfile("./propertyFile/framework.properties","statusline_Create");
	String content = putil.getPropertyfile("./propertyFile/framework.properties","content_type1");
	
	//3 called specbuilder class
	Spec_builder sp = new Spec_builder();
	 RequestSpecification request = sp.request(jsonBody, content);
	 ResponseSpecification response = sp.response(201, stautsline, "message", "Created", content, "Server", "nginx", 7000l);
	
	Response res = RestAssured.given().relaxedHTTPSValidation()
	.spec(request).when().post(baseurl+r_endpoint).then().spec(response).extract().response();
	
	//get data form body
	JsonPath jp = new JsonPath(res.asPrettyString());
	String email = jp.getString("data.email");
	Object id = jp.get("data.userId");
	
	Store_properties ps = new Store_properties();
	ps.store("./propertyFile/StoreProperty.properties", "emailId", email);
	ps.store("./propertyFile/StoreProperty.properties", "ShopperId", ""+id+"");
	
	}

}
