package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import com.ecommerce.generic.WebDriverUtility.WebDriverUtility;

public class CheckoutPage {
	
	WebDriver driver;

	WebDriverUtility wutil=new WebDriverUtility();
	
	@FindBy(xpath="//p[text()='Checkout']/parent::button")
	private WebElement checkoutButton;
	
	@FindBy(xpath="//div[text()='Total']/parent::div/following-sibling::button")
	private WebElement payButton;
	
	@FindBy(xpath="//div[@class='welcome-message desktop-only']/h3")
	private WebElement payWithWindowMessage;
	
	public CheckoutPage(WebDriver driver) {
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);

	}

	public WebElement getCheckoutButton() {
		return checkoutButton;
	}

	public WebElement getPayButton() {
		return payButton;
	}
	
	
	public void checkoutProduct() throws InterruptedException
	{
		checkoutButton.click();
		
		Reporter.log("Checkout Page is Displayed.", true);
		
	}
	
}
