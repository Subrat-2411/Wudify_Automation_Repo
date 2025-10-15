package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FAQPage {

	
	@FindBy(xpath="//div[text()='Frequently Asked Questions']")
	private WebElement headerText;
	
	public FAQPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	public WebElement getHeaderText() {
		return headerText;
	}
	
	
}
