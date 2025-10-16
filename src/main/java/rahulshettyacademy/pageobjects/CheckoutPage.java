package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstructComponents.AbstructComponent;

public class CheckoutPage extends AbstructComponent{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectCountry;
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement country;
	@FindBy(css=".action__submit")
	WebElement submit;
	By result=By.cssSelector(".ta-results");
	public void selectCountry(String countryName)
	{
		Actions a = new Actions(driver);
		a.sendKeys(selectCountry, countryName).build().perform();
		wailForElementToAppear( result);
		country.click();
	}
	public ConfirmationPage submitOrder() throws InterruptedException
	{

		
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",submit);
		Thread.sleep(500);
		submit.click();
		
		
			
			return new ConfirmationPage(driver);
			
			
		
	}
	
	

}
