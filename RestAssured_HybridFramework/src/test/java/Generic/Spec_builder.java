package Generic;

import org.hamcrest.Matchers;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Spec_builder {
	
	
	@BeforeMethod
	public RequestSpecification request(String body, String Content) {
	RequestSpecBuilder rq = new RequestSpecBuilder();
	RequestSpecification req = rq.setBody(body).setContentType(Content).build();
	return req;
	
	}
	
	@AfterMethod
	public ResponseSpecification response(int code, String line, String B_key, String B_value, String content, String H_key, String H_value, long time) {
		ResponseSpecBuilder sp = new ResponseSpecBuilder();
		ResponseSpecification res = sp.expectStatusCode(code)
				.expectStatusLine(line)
				.expectBody(B_key,Matchers.equalTo(B_value))
		        .expectContentType(content)
		        .expectHeader(H_key,Matchers.equalTo(H_value))
		        .expectResponseTime(Matchers.lessThanOrEqualTo(time)).build();
		return res;
	}
}
