package com.ninza.hrm.api.employeeTest;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import PojoClassUtility.EmployeePOJO;
import PojoClassUtility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EmployeeTest {
	@Test
	public void addEmployeeTest() {
		public void PostDataToServer() {
			String projectName;
			
			//Create an Object to PojoCLass
			Random random = new Random();
			int ran = random.nextInt(5000);
			//API-1 ==> add a project in side server
			ProjectPojo pObj = new ProjectPojo("Airtel_"+ran, "Created", "Deepak");
		
		 Response resp = given()
			.contentType(ContentType.JSON).body(pObj)
			.when().post("http://49.249.28.218:8091/addProject");
			resp.then().assertThat().statusCode(201).log().all();
			
			//Capture projectName from the from the response
			String projectName = resp.jsonPath().get("projectName");
			System.out.println(projectName);
			
			//API-2  ==> add employee to sameproject
			/* "designation": "string",
			  "dob": "dd/MM/yyyy",
			  "email": "string",
			  "empName": "string",
			  "experience": 0,
			  "mobileNo": "string",
			  "project": "string",
			  "role": "string",
			  "username": "string" */
			
			EmployeePOJO empObj = new EmployeePOJO("architech", "01/11/2002", "demo123@gmail.com", "Airtel_"+ran, 2, "7096875742", projectName, "ROLE_EMPLOYEE", "Airtel_"+ran );
			given()
			.contentType(ContentType.JSON)
			.body(empObj)
			.when()
			.post("http://49.249.28.218:8091/employees")
			.then()
			.assertThat().statusCode(201)
			.log().all();
	}
}
