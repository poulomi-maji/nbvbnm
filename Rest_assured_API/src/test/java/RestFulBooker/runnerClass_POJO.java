package RestFulBooker;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO.Booking_dates_pojo;
import POJO.restfulBooker_mainPOJO;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class runnerClass_POJO {
	
	@Test
	public void Create() throws JsonProcessingException {
		
		
		
		restfulBooker_mainPOJO rs = new restfulBooker_mainPOJO();
		rs.setFirstname("Poulomi");
		rs.setLastname("Maji");
		rs.setTotalprice(123);
		rs.setDepositpaid(true);
		
		Booking_dates_pojo bd = new Booking_dates_pojo();
		bd.setCheckin("2013-02-23");
		bd.setCheckout("2014-10-23");
		
		rs.setBookingdates(bd);
		rs.setAdditionalneeds("Dinner");
		
		
		ObjectMapper obj = new ObjectMapper();
		String Jsonbody = obj.writerWithDefaultPrettyPrinter().writeValueAsString(rs);
		System.out.println(Jsonbody);
		
        
		 RestAssured.given().body(Jsonbody).contentType("application/json")
		.when().post("https://restful-booker.herokuapp.com/booking")
		.then().assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK")
		.and().time(Matchers.lessThanOrEqualTo(6000l)).log().all()
		.and().body("booking.firstname",Matchers.equalTo("Poulomi"),"booking.lastname",Matchers.equalTo("Maji"))
		.and().headers("server", Matchers.equalTo("Heroku"),"Via",Matchers.equalTo("1.1 heroku-router")).log().all();
		//.and().body("bookingid", Matchers.equalTo(id)).extract().response();
		 
//		 String Json_body = response.asPrettyString();
//		 
//		 JsonPath jp = new JsonPath(Json_body);
//		 String id = jp.getString("bookingid");
//		
	
	}

}
