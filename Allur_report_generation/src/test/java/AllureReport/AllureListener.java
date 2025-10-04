package AllureReport;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AllureListener implements ITestListener {

    private static String getTestMethodName(ITestResult iTestResult) {
        return iTestResult.getMethod().getConstructorOrMethod().getName();
    }

    public void saveScreenshotToFile(WebDriver driver, String methodName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File dest = new File("./screenshots/" + methodName + "_" + timestamp + ".png");

        try {
            FileUtils.copyFile(src, dest);
            System.out.println("/Screenshot saved to: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        WebDriver driver = ((BaseClass) testClass).getDriver();  // BaseClass should have getDriver()

        if (driver != null) {
            saveScreenshotToFile(driver, getTestMethodName(result));
        }
    }

    @Override
    public void onStart(ITestContext iTestContext) {
        System.out.println("Test Started: " + iTestContext.getName());
    }

}