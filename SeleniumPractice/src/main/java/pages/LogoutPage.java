package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LogoutPage{
	
	@FindBy(xpath = "(//a[@href='#'])[2]") WebElement admin;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/logout']") WebElement logout;
	@FindBy(xpath = "//b[text()='7rmart supermarket1']") WebElement homepage;
	public WebDriver driver;
	WaitUtility wait= new WaitUtility();
	
	public LogoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void adminClick() {
		
		wait.waitForElementToBeClickable(driver, admin);
		admin.click();
	}
	
	public void logoutClick() throws InterruptedException
	{	Thread.sleep(3000);
		logout.click();
	}
	
	public Boolean homepageCheck() {
		wait.waitForElementToBeClickable(driver, homepage);
		return homepage.isDisplayed();
	}

}
