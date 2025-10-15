package com.ecommerce.objectRepository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.generic.fileUtility.FileUtility;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This page contains all the elements of LoginPage.
 */
public class LoginPage {
	
	FileUtility futil=new FileUtility();

	@FindBy(xpath="//div[@class='mb-8']/div")
	private WebElement headerText;
	
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTextField;
	

	@FindBy(xpath="//input[@name='password']")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	
	public WebElement getHeaderText() {
		return headerText;
	}


	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	public void login() throws IOException
	{
		emailTextField.sendKeys(futil.getDataFromPropertyFile("emailid"));
		
		passwordTextField.sendKeys(futil.getDataFromPropertyFile("password"));
		
		loginButton.click();
		
	}
	
}
