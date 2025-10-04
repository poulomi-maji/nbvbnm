package com.ninza.hrm.api.projectTest;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;
import com.ninza.hrm.api.pojoclass.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

public class ProjectTest {
	String projectName;
	ProjectPojo pObj;
	@Test
	public void addSingleProjectWithCreatedTest() throws SQLException {
	//Create an Object to PojoCLass
	Random random = new Random();
	int ran = random.nextInt(500000);
	String expSucMsg = "Successfully Added";
	projectName = "Banana"+ran;
	pObj = new ProjectPojo(projectName, "Created", "Deepak");
	
	//verify the projectName in API layer
	Response resp = given()
	.contentType(ContentType.JSON)
	.body(pObj)
	.when()
	.post("http://49.249.28.218:8091/addProject");
	resp.then()
	.assertThat().statusCode(201)
	.assertThat().time(Matchers.lessThan(3000L))
	.assertThat().contentType(ContentType.JSON)
	.log().all();
	String actMsg = resp.jsonPath().get("msg");
	Assert.assertEquals(expSucMsg, actMsg);
	
	//verify the projectName in DB layer
	boolean flag = false;
	Driver driverRef = new Driver();
	DriverManager.registerDriver(driverRef);
	Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%", "root");
	ResultSet result = con.createStatement().executeQuery("select * from project");
	while (result.next()) {
		if(result.getString(4).equals(projectName)) {
			flag = true;
			break;
		};
	}
	con.close();
	Assert.assertTrue(flag, "Project in DB is not verified");
	
} @Test(dependsOnMethods="addSingleProjectWithCreatedTest")
	public void createDuplicateProjectTest() {
	given()
	.contentType(ContentType.JSON)
	.body(pObj)
	.when()
	.post("http://49.249.28.218:8091/addProject")
	.then()
	.assertThat().statusCode(409)
	.log().all();
	
//	Random random = new Random();
//	int ran = random.nextInt(500000);
//	String expSucMsg = "Successfully Added";
//	String projectName = "Banana"+ran;
//	ProjectPojo pObj = new ProjectPojo(projectName, "Created", "Deepak");
//	
//	//verify the projectName in API layer
//	Response resp = given()
//			.contentType(ContentType.JSON)
//			.body(pObj)
//			.when()
//			.post("http://49.249.28.218:8091/addProject");
//	
//	resp.then()
//		.assertThat().statusCode(201)
//		.assertThat().time(Matchers.lessThan(3000L))
//		.assertThat().contentType(ContentType.JSON)
//		.log().all();
//	
//	String actMsg = resp.jsonPath().get("msg");
//	Assert.assertEquals(expSucMsg, actMsg);
	

	}
}