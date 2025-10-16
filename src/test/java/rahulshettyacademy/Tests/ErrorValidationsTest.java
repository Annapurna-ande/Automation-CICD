/*package rahulshettyacademy.Tests;
import java.io.IOException;
//package rahulshettyacademy.pageobjects;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import rahulshettyacademy.pageobjects.LandingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
public class ErrorValidationsTest extends BaseTest{
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
		
		public void LoginErrorValidation() throws InterruptedException, IOException
		{
		
			
		landingPage.loginApplication("name@gmail.com","aNNAPURNA@123");
		Assert.assertEquals("Incorrect email or  password.", landingPage.getErrorMessage());
		
	}
		@Test
		public void ProductErrorValidation() throws InterruptedException, IOException
		{
		String productName = "ZARA COAT 3";
		String name="annapurna@gmail.com";
		String pwd="aNNAPURNA@123";
				
		ProductCatalogue productCatalogue=landingPage.loginApplication(name,pwd);
		
		List<WebElement> products=productCatalogue.getProductList();
		
		productCatalogue.addProductToCart(productName);
		CartPage cartPage=productCatalogue.goToCardPage();
		
		//CartPage cartPage=new CartPage(driver);
		Boolean match=cartPage.VerifyProductDisplay("ZARA COAT 33");
		
		Assert.assertFalse(match);
		}

}




*/


package rahulshettyacademy.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException {

	
		landingPage.loginApplication("annapurna@gmail.com", "aNNAPURNA@1234");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}
	

	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException
	{

		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("annapurna@gmail.com", "aNNAPURNA@123");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCardPage();
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	

	}

	
	

}

