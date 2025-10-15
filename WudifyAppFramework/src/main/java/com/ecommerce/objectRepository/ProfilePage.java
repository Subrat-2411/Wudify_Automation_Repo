package com.ecommerce.objectRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {
	
	WebDriver driver;

	@FindBy(xpath="//input[@value='Hari']")
	private WebElement firstNameTextField;
	
	@FindBy(xpath="//input[@value='Kumar']")
	private WebElement lastNameTextField;
	
	@FindBy(xpath="//input[@value='sahooroja@gmail.com']")
	private WebElement emailTextField;
	
	@FindBy(xpath="//input[@value='07568915749']")
	private WebElement phonenumberTextField;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement updateProfileButton;
	
	public ProfilePage(WebDriver driver) {
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPhonenumberTextField() {
		return phonenumberTextField;
	}

	public WebElement getUpdateProfileButton() {
		return updateProfileButton;
	}
	
	public void updateProfile(String firstName) throws InterruptedException
	{
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].value='';",firstNameTextField);
		
		firstNameTextField.sendKeys(firstName);
		
		updateProfileButton.click();
	}
	
}
