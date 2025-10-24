package page;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Summary {
//	@Test(priority=3)
	WebDriver driver;
	
	By cart = By.className("shopping_cart_link");
	By first = By.id("item_4_title_link");
	By second = By.id("item_0_title_link");
	
	public Summary(WebDriver driver){
		this.driver = driver;
		
	}
	
	public void cartVerification() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.findElement(cart).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='shopping_cart_badge']")));
		WebElement itemNumber = driver.findElement(By.xpath("//span[@class='shopping_cart_badge']"));
		String count = itemNumber.getText();
		System.out.println(count);
		String FirstItemName = "Sauce Labs Backpack";
		String SecondItemName = "Sauce Labs Bike Light";
		wait.until(ExpectedConditions.elementToBeClickable(first));
		wait.until(ExpectedConditions.elementToBeClickable(second));
//		WebElement verifyOne = driver.findElement(By.id("item_4_title_link"));
		String Backpack = driver.findElement(first).getText();
		String Bikelight = driver.findElement(second).getText();
		
		if (Backpack.equals(FirstItemName) && Bikelight.equals(SecondItemName)) {
			System.out.println("Cart items verification sucessfull");
		}
		
		else {
			
			System.out.println("Cart items are not matched");
		}	
	}
	
}
