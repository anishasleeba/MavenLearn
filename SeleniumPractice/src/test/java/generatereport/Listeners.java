package generatereport;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utilities.ExtentReportUtility;

import java.io.File;
import java.nio.file.Files;
import java.lang.reflect.Field;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Listeners implements ITestListener{
	
	ExtentTest test;

	ExtentReports extent = ExtentReportUtility.createExtentReports();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	public void onTestStart(ITestResult result) {

		ITestListener.super.onTestStart(result);
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);

	}

	public void onTestSuccess(ITestResult result) {

		ITestListener.super.onTestSuccess(result);
		extentTest.get().log(Status.PASS, "Test Passed");

	}

//public void onTestFailure(ITestResult result) {
//
//    ITestListener.super.onTestFailure(result);
//
//    extentTest.get().log(Status.FAIL, "Test Failed");
//    extentTest.get().fail(result.getThrowable());
//
//    WebDriver driver = null;
//
//    try {
//
//        driver = (WebDriver) result.getTestClass()
//                .getRealClass()
//                .getDeclaredField("driver")
//                .get(result.getInstance());
//
//        // Capture screenshot
//        File screenshot = ((TakesScreenshot) driver)
//                .getScreenshotAs(OutputType.FILE);
//
//        // Create screenshot folder
//        File folder = new File("./screenshots");
//        System.out.println("Screenshot folder path: " + folder.getAbsolutePath());
//        System.out.println("Folder created: " + folder.mkdirs());
//        folder.mkdirs();
//
//        // Screenshot name
//        String screenshotName =
//                result.getMethod().getMethodName() + "_"
//                + System.currentTimeMillis() + ".png";
//
//        File destination = new File(folder, screenshotName);
//
//        // Copy screenshot to destination
//        Files.copy(screenshot.toPath(), destination.toPath());
//        System.out.println("Screenshot saved: " + destination.getAbsolutePath());
//
//        // Attach screenshot to Extent Report
//        extentTest.get().addScreenCaptureFromPath(
//                destination.getAbsolutePath());
//
//    } catch (Exception e) {
//        e.printStackTrace();
//    }
//}
	

public void onTestFailure(ITestResult result) {

    ITestListener.super.onTestFailure(result);

    extentTest.get().log(Status.FAIL, "Test Failed");
    extentTest.get().fail(result.getThrowable());

    WebDriver driver = null;

    try {
        Class<?> testClass = result.getInstance().getClass();
        Field driverField = null;

        while (testClass != null) {
            try {
                driverField = testClass.getDeclaredField("driver");
                break;
            } catch (NoSuchFieldException e) {
                testClass = testClass.getSuperclass();
            }
        }

        if (driverField == null) {
            throw new NoSuchFieldException("driver field not found");
        }

        driverField.setAccessible(true);
        driver = (WebDriver) driverField.get(result.getInstance());

        File screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File folder = new File("./screenshots");
        folder.mkdirs();

        String screenshotName = result.getMethod().getMethodName()
                + "_" + System.currentTimeMillis() + ".png";

        File destination = new File(folder, screenshotName);

        Files.copy(screenshot.toPath(), destination.toPath());

        extentTest.get().addScreenCaptureFromPath(
                destination.getAbsolutePath());

        System.out.println("Screenshot saved: "
                + destination.getAbsolutePath());

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public void onTestSkipped(ITestResult result) {
		ITestListener.super.onTestSkipped(result);
		extentTest.get().log(Status.SKIP, "Test Skipped");
		//String testMethodName = result.getMethod().getMethodName();

	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}
public void onTestFailedWithTimeout(ITestResult result) {

		ITestListener.super.onTestFailedWithTimeout(result);
	}

	public void onStart(ITestContext context) {

		ITestListener.super.onStart(context);
	}

	public void onFinish(ITestContext context) {

		ITestListener.super.onFinish(context);
		extent.flush();
	}

}
