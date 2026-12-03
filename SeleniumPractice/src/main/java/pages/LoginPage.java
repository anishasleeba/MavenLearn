package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {
	@FindBy (xpath ="//input[@name='username']") WebElement user; //Defining the locator. We are identifying the username field and storing its reference in the variable user
	@FindBy (xpath ="//input[@name='password']") WebElement pass;
	@FindBy (xpath ="//button[@type='submit']") WebElement signin;
	@FindBy (xpath="//a[text()='Home']") WebElement dashboardtext;
	@FindBy (xpath="//div[contains(@class,'alert-dismissible')]") WebElement invalidcredentialdiv;
	
	public WebDriver driver;
	WaitUtility wait = new WaitUtility();
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Without PageFactory: I tell Selenium to find the element right now.
	//With PageFactory: I declare how to find the element, initialize it through PageFactory, and Selenium finds it when I use it.
	
	public void enterUsername(String username) {
		user.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		pass.sendKeys(password);
	}
	
	public void clickSubmit() {
		signin.click();
	}
	
	public Boolean isDashboardDisplayed() {
		
		wait.waitForElementToBeClickable(driver, dashboardtext);
		return dashboardtext.isDisplayed();
	}
	
	public Boolean isAlertDisplayed() {
		return invalidcredentialdiv.isDisplayed();
	}
}
