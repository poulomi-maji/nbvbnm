package spec_builder;

import org.hamcrest.Matchers;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder {
	
	@BeforeMethod
	public RequestSpecification request(String body, String content ) 
	{
		RequestSpecBuilder s = new RequestSpecBuilder();
		 RequestSpecification req = s.setBody(body).
				 setContentType(content).build();
		 return req;		 
	}
	
	@AfterMethod
	public ResponseSpecification response(int code, String line, long time, String b_Key, String b_value, String h_Key, String h_value) 
	{
		ResponseSpecBuilder s = new ResponseSpecBuilder();
		ResponseSpecification res = s.expectStatusCode(code).expectStatusLine(line)
				.expectResponseTime(Matchers.lessThanOrEqualTo(time)).expectBody(b_Key, Matchers.equalTo(b_value))
				.expectHeader(h_Key, Matchers.equalTo(h_value)).build();
		return res;
	}

}
