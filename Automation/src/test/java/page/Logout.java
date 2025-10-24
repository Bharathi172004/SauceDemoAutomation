package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;

public class Logout {
//	@Test(priority=7)
	WebDriver driver;
	
	By menus = By.id("react-burger-menu-btn");
	By slideBar = By.id("logout_sidebar_link");
	
	public Logout(WebDriver driver){
		
		this.driver = driver;	
	}
	public void logOutWeb()  {
		
		try {
		WebDriverWait stay = new WebDriverWait(driver, Duration.ofSeconds(10));
		stay.until(ExpectedConditions.elementToBeClickable(menus));
		driver.findElement(menus).click();
		
		stay.until(ExpectedConditions.elementToBeClickable(slideBar));
		
		driver.findElement(slideBar).click();
		System.out.println("LogOut Succesfull");
		}
		catch(Exception e) {
			System.out.println("LogOut Failed "+ e);
		}
		
	}

}
