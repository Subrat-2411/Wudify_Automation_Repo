package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	
	/**
	 * @author Subrat Kumar Sahoo
	 * 
	 * This page contains all the elements of LoginPage.
	 */
	@FindBy(xpath="//a[@href='/auth/login']")
	private WebElement loginLink;
	
	
	
	public WelcomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getLoginLink() {
		return loginLink;
	}
	
	public void navigateLogin()
	{
		loginLink.click();
	}
	
	
	

}
