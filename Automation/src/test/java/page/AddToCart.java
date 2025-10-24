package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;

public class AddToCart{
//	@Test(priority=2)
	WebDriver driver;
	By item = By.id("item_4_img_link");
	By product = By.id("item_0_img_link");
    By adding = By.id("add-to-cart");
	
	public AddToCart(WebDriver driver){
		this.driver = driver;
	}
	
	public void SelectItem() {
		try {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(item).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(adding));
		driver.findElement(adding).click();
		driver.navigate().back();
		
 
		wait.until(ExpectedConditions.elementToBeClickable(product));
		driver.findElement(product).click();
 wait.until(ExpectedConditions.elementToBeClickable(adding));
        driver.findElement(adding).click();
        	
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	

}
