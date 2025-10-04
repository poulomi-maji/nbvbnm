package AllureReport;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;


@Listeners(AllureReport.AllureListener.class)
public class runnerscript extends BaseClass {
	
	@Test
	@Description("perform login operation")
	@Epic("EP001")
	@Feature("enter usn and pwd and perfrom login")
	@Story("story:Login should be done")
	@Step("valid login")
	@Severity(SeverityLevel.BLOCKER)
	public void Login() 
	{
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
	}
	
	@Test
	@Description("verify dashboard page is displayed..")
	@Epic("EP002")
	@Feature("Feature1: Dashboard Page")
	@Story("story:verify dashboard")
	@Step("verify dashboard")
	@Severity(SeverityLevel.MINOR)
	public void verification() 
	{
		 boolean header = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		 Assert.assertEquals(header, false);
		
	}
	
	@Test(enabled = false)
	public void skiptest() 
	{
		System.out.println("==skipped==");
	}
	
	@AfterClass
	public void AC()
	{
		driver.quit();
	}
}
