package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.generic.WebDriverUtility.WebDriverUtility;

/**
 * @ Subrat Kumar Sahoo
 * This page contains all the elements of HomePage.
 */
public class HomePage {
	
	WebDriver driver;
	
	WebDriverUtility wutil=new WebDriverUtility();
	
	@FindBy(xpath="//a[text()='Terms & Conditions']")
	private WebElement termsAndConditionsLink;
	
	@FindBy(xpath="//a[text()='FAQ']")
	private WebElement FAQLink;

	@FindBy(xpath="//p[text()='Saved Items']/preceding-sibling::*[name()='svg']")
	private WebElement wishlistIcon;
	
	@FindBy(xpath="//p[text()='Cart']/preceding-sibling::*[name()='svg']")
	private WebElement cartIcon;
	
	@FindBy(xpath="//input[@placeholder='Search products']")
	private WebElement searchTextField;
	
	@FindBy(xpath="//div[@class='relative flex gap-1 items-center login-container']/*[local-name()='svg']")
	private WebElement profileIcon;
	
	@FindBy(xpath="//div[text()='My Profile']")
	private WebElement myProfileLink;
	
	@FindBy(xpath="//div[text()='Log out']")
	private WebElement logOutLink;
	
	public HomePage(WebDriver driver) {
		
		this.driver=driver;

		
		PageFactory.initElements(driver, this);
	}
	
	

	public WebElement getCartIcon() {
		return cartIcon;
	}



	public WebElement getSearchTextField() {
		return searchTextField;
	}



	public WebElement getProfileIcon() {
		
		return profileIcon;
	}
	
	
	
	public WebElement getWishlistIcon() {
		return wishlistIcon;
	}

	public WebElement getMyProfileLink() {
		return myProfileLink;
	}

	public WebElement getLogOutLink() {
		return logOutLink;
	}


	public WebElement getFAQLink() {
		return FAQLink;
	}
	
	

	public WebElement getTermsAndConditionsLink() {
		return termsAndConditionsLink;
	}



	public void logout()
	{
		wutil.mouseHover(driver, profileIcon);
		
		logOutLink.click();
		
	}
	
	public void navigateProfile()
	{
		wutil.mouseHover(driver, profileIcon);
		
		myProfileLink.click();
		
	}
}
