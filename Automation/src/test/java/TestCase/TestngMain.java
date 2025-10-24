package TestCase;

import java.io.IOException;

import org.testng.annotations.Test;

import BaseCase.BaseClass;
import page.AddToCart;
import page.CaptureMessage;
import page.Checkout;
import page.Login;
import page.Logout;
import page.OrderInformation;
import page.Summary;

public class TestngMain extends BaseClass{
	
	@Test(priority=1)
	public void logged() throws Exception {
		Login login = new Login(driver);
		//login.loginUsingSwitch();
		login.LoginPage();
		
	}
	
	@Test(priority=2)
	public void addedToCart() {
		try {
		AddToCart carts = new AddToCart(driver);
		carts.SelectItem();
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	@Test(priority=3)
	public void verification() {	
		try {
			
			Summary verify = new Summary(driver);
			verify.cartVerification();
			
			}
			catch(Exception e) {
				System.out.println(e);
			}		
	}
	
	@Test(priority=4)
	public void toCheckOut() throws IOException {
		Checkout checkk = new Checkout(driver);
		checkk.EnterExcelDetails();
		
	}
	
	@Test(priority=5)
	public void toOrder () {
		OrderInformation OrdCheckk = new OrderInformation(driver);
		OrdCheckk.orderData();
	}
	
	 
	
	@Test(priority=7)
	public void toLogout() {
		
		Logout outData = new Logout(driver);
		outData.logOutWeb();		
	}
	
}
