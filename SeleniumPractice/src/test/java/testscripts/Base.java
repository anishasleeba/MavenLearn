package testscripts;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;

public class Base {
	
	FileInputStream f;
	Properties p;
	public WebDriver driver;
	
	@BeforeMethod
	@Parameters("browser")
	public void initializeBrowser(String browser) throws Exception {
		
		
		
		try {
			p = new Properties(); //"Create a thing that can hold the values from my properties file."
			f =new FileInputStream (Constant.URLPATH); //"Open my config.properties file so Java can read it."
			p.load(f); //"Take whatever is inside that file and put it into my Properties box."
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();	
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();	
		}
		else {
			throw new Exception("Invalid browser");
		}
	
		driver.get(p.getProperty("url"));
		driver.manage().window().maximize();
	}
	
	@AfterMethod
	public void close() {
		//driver.close();
		//driver.quit();
	}

}
