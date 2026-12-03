package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.LogoutPage;
import utilities.ExcelUtility;

public class LogoutTest extends Base{
	
	@Test(retryAnalyzer = retry.Retry.class)
	public void LogoutCheck() throws IOException, InterruptedException {
		String username =ExcelUtility.getStringData(1, 0, "LoginPage");
		String password =ExcelUtility.getStringData(1, 1, "LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickSubmit();
		
		LogoutPage logout = new LogoutPage(driver);
		logout.adminClick();
		logout.logoutClick();
		Boolean bool = logout.homepageCheck();
		Assert.assertTrue(bool,"LOgout not sucessfull");
		
		
	}

}
