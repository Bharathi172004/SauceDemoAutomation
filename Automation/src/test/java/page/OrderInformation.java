package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;

public class OrderInformation  {
//	@Test(priority=5)
	WebDriver driver;
	By product = By.id("item_4_title_link");
	By pro = By.id("item_0_title_link");
	By ordFinish = By.id("finish");
	
	public OrderInformation(WebDriver driver){
		this.driver = driver;
	}
	public void orderData(){
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.className("summary_info")));
		List<WebElement> details = driver.findElements(By.className("summary_info"));
		for (int i=0 ; i<details.size(); i++ ) {
			String[] vallues = details.get(i).getText().split("\n");
			 for (int j = 0; j < vallues.length; j++) {
			        String line = vallues[j].trim();
			        if (!line.equalsIgnoreCase("Cancel") && !line.equalsIgnoreCase("Finish")) {
			            System.out.println(line);
			        }
			    }
			
		}
		
		String FirstItemName = "Sauce Labs Backpack";
		String SecondItemName = "Sauce Labs Bike Light";
		
		wait.until(ExpectedConditions.elementToBeClickable(product));
		wait.until(ExpectedConditions.elementToBeClickable(pro));
//		WebElement verifyOne = driver.findElement(By.id("item_4_title_link"));
		String checkOne = driver.findElement(product).getText();
		String checkTwo = driver.findElement(pro).getText();
		
		if (checkOne.equals(FirstItemName) && checkTwo.equals(SecondItemName)) {
			System.out.println(" Summary Succesfull");
		}
		
		else {
			
			System.out.println(" Summary not Succesfull");
		}
		
		driver.findElement(ordFinish).click();
	}

}
