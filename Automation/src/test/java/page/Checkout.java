package page;

import java.io.IOException;
//import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;

//import Utility.ExcelReadData;

public class Checkout{
	
//	@Test(priority=4)
	WebDriver driver;
	By clicking = By.id("checkout");
	By firstName = By.id("first-name");
	By lastName = By.id("last-name");
	By postCode  = By.id("postal-code");
	By clicking1 = By.id("continue");
	
	public Checkout(WebDriver driver) {
		this.driver = driver;
	}
	public void EnterExcelDetails() throws IOException {
 
	     driver.findElement(clicking).click();
	     
	     try {
	    	 
			     WebDriverWait waitMin = new WebDriverWait(driver, Duration.ofSeconds(10));
			     waitMin.until(ExpectedConditions.elementToBeClickable(firstName));
			     waitMin.until(ExpectedConditions.elementToBeClickable(lastName));
			     waitMin.until(ExpectedConditions.elementToBeClickable(postCode));
			     driver.findElement(firstName).sendKeys("Bharathi");
			     driver.findElement(lastName).sendKeys("Mariyapillai");
			     driver.findElement(postCode).sendKeys("60606");
			     driver.findElement(clicking1).click();
	     }
	     
	     catch(Exception e){
	    	 System.out.println(e.getMessage());
	    	 
	     }
	     
	}
	
}
