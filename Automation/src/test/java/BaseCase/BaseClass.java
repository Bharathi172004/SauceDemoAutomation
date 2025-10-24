package BaseCase;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
//import org.testng.annotations.Test;

public class BaseClass {
	
	public static WebDriver driver;
	
//	@Test(priority=1)
	@BeforeSuite
	public void BrowserOpening() {
		
		HashMap <String,Object > popupsHandle = new HashMap<>();
		
		popupsHandle.put("credentials_enable_service", false); 
		popupsHandle.put("profile.password_manager_enabled", false); 
		popupsHandle.put("profile.password_manager_leak_detection", false);
        
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", popupsHandle);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
		
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterSuite
	public void CloseBrowse() {
		driver.quit();
	}

}
