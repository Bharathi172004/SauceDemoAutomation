package page;



import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
//import org.testng.Assert;
//import org.testng.annotations.Test;

//import Utility.ExcelReadData;

public class Login {
	
	WebDriver driver;
	
	By userName= By.xpath("//input[@id=\"user-name\"]");
	By pass=By.xpath("//input[@id=\"password\"]");
	By submit=By.xpath("//input[@id=\"login-button\"]");
	
	public Login(WebDriver driver){
		this.driver = driver;
	}
	
	
//	   @Test(priority=1)
//	@Test
	public void LoginPage() {	
		driver.findElement(userName).sendKeys("standard_user");
		driver.findElement(pass).sendKeys("secret_sauce");
		
		driver.findElement(submit).click();
		
		String expected = "https://www.saucedemo.com/inventory.html";
		String actuval = driver.getCurrentUrl();
//		Assert obj1 = new Assert(driver);
		System.out.println("The current page url is:"+ expected );
		
		if(actuval.equals(expected)) {
			System.out.println("Login Sucessful: "+actuval);
		}
		else {
			System.out.println("Login Failled: "+ expected);
		}
		
		
	}

}
