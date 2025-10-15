package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TermsAndConditionsPage {

	@FindBy(xpath="//div[contains(text(),'Terms & Conditions')]")
	private WebElement headerText;
	
	public TermsAndConditionsPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);

	}

	public WebElement getHeaderText() {
		return headerText;
	}


}
