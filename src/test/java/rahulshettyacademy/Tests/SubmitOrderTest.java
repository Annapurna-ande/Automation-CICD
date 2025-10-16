package rahulshettyacademy.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
public class SubmitOrderTest extends BaseTest{
	String productName = "ZARA COAT 3";
	String name="annapurna@gmail.com";
	String pwd="aNNAPURNA@123";
		@Test(dataProvider="getData",groups={"Purchase"})
		public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException
		{
		
		//String name="annapurna@gmail.com";
		//String pwd="aNNAPURNA@123";
		
			
			//LandingPage landingPage=launchApplication();
		
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"),input.get("pwd"));
		
		List<WebElement> products=productCatalogue.getProductList();
		
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartPage=productCatalogue.goToCardPage();
		
		//CartPage cartPage=new CartPage(driver);
		boolean match=cartPage.VerifyProductDisplay(input.get("productName"));
		
		Assert.assertTrue(match);
		CheckoutPage checkOutPage= cartPage.goToCheckout();
		
		checkOutPage.selectCountry("india");
		
		
		ConfirmationPage confirmationPage=checkOutPage.submitOrder();
		String confirmMessage=confirmationPage.getConfirmationMessage();
		
		
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		}
		@Test(dependsOnMethods= {"submitOrder"})
		
		
		public void orderHistoryTest()
		{
			//ZARA COAT 3
			ProductCatalogue productCatalogue=landingPage.loginApplication(name,pwd);
			OrderPage orderPage=productCatalogue.goToOrdersPage();
			
			Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
			
		}
		
		//Extent Reports
		@DataProvider
		public Object[][] getData() throws IOException
		{
		/*	HashMap<String,String> map=new HashMap<String,String>();
			map.put("email", "annapurna@gmail.com");
			map.put("pwd", "aNNAPURNA@123");
			map.put("productName", "ADIDAS ORIGINAL");
			
			HashMap<String,String> map1=new HashMap<String,String>();
			map1.put("email", "poorna@gmail.com");
			map1.put("pwd", "P00rna@123");
			map1.put("productName", "ZARA COAT 3");
			*/
			List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");
		// or below one also correct	
		//	return new Object[][] {{"annapurna@gmail.com","aNNAPURNA@123","ADIDAS ORIGINAL"},{"poorna@gmail.com","P00rna@123","ZARA COAT 3"}};
			return new Object[][] {{data.get(0)},{data.get(1)}};
		}
		
}
