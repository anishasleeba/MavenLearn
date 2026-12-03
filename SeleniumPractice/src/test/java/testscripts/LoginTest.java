package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {

	@Test
	public void ValidUsernameAndValidPassword() throws IOException {
		String username = ExcelUtility.getStringData(1, 0, "LoginPage");
		String password = ExcelUtility.getStringData(1, 1, "LoginPage");
		
		LoginPage lp=new LoginPage(driver);
		lp.enterUsername(username);
		lp.enterPassword(password);
		lp.clickSubmit();
	
		Boolean homepage = lp.isDashboardDisplayed();
		Assert.assertTrue(homepage, Constant.ASSERTLOGINVALIDCRED);
		
		
	}
	
	//@Test
	public void InvalidUsernameAndValidPassword() throws IOException {
		String username = ExcelUtility.getStringData(2, 0, "LoginPage");
		String password = ExcelUtility.getStringData(2, 1, "LoginPage");
		
		LoginPage lp=new LoginPage(driver);
		lp.enterUsername(username);
		lp.enterPassword(password);
		lp.clickSubmit();
		Boolean homepage = lp.isAlertDisplayed();
		Assert.assertTrue(homepage, Constant.ASSERTLOGININVALIDUSE);
	}
	
	//@Test
	public void ValidUsernameAndInvalidPassword() throws IOException {
		String username = ExcelUtility.getStringData(3, 0, "LoginPage");
		String password = ExcelUtility.getStringData(3, 1, "LoginPage");
		
		LoginPage lp=new LoginPage(driver);
		lp.enterUsername(username);
		lp.enterPassword(password);
		lp.clickSubmit();
		Boolean homepage = lp.isAlertDisplayed();
		Assert.assertTrue(homepage, Constant.ASSERTLOGININVALIDPASS);
	}
	//@Test
	public void InvalidUsernameAndInvalidPassword() throws IOException {
		String username = ExcelUtility.getStringData(4, 0, "LoginPage");
		String password = ExcelUtility.getStringData(4, 1, "LoginPage");
		
		LoginPage lp=new LoginPage(driver);
		lp.enterUsername(username);
		lp.enterPassword(password);
		lp.clickSubmit();
		Boolean homepage = lp.isAlertDisplayed();
		Assert.assertTrue(homepage, Constant.ASSERTLOGININVALIDCRED);
	}
}
