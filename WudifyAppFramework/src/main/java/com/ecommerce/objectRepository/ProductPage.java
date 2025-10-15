package com.ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductPage {

	/**
	 * @author Subrat Kumar Sahoo
	 * 
	 * This page contains all the elements of LoginPage.
	 */

	WebDriver driver;
	
	@FindBy(xpath="//p[text()='Buy now']/preceding-sibling::*[name()='svg']")
	private WebElement buyNowButton;

	@FindBy(xpath = "//p[text()='Saved Items']/preceding-sibling::*[name()='svg']")
	private WebElement savedItemsIcon;

	@FindBy(xpath = "//p[text()='View Cart']/parent::button")
	private WebElement viewCartButton;

	@FindBy(xpath = "//p[text()='Add to cart']")
	private WebElement addCartButton;

	@FindBy(xpath = "//div[@class='cursor-pointer']/*[local-name()='svg']")
	private WebElement wishlistIcon;

	@FindBy(xpath = "//div[@aria-label='Copy this link']/*[name()='svg']")
	private WebElement copyLinkIcon;

	@FindBy(xpath = "//div[contains(@class,'MuiAlert-message')]")
	private WebElement confirmMessage;

	@FindBy(xpath = "//button[@title='Close']/*[name()='svg']")
	private WebElement closeMessageIcon;

	public ProductPage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

	public WebElement getSavedItemsIcon() {
		return savedItemsIcon;
	}

	public WebElement getViewCartButton() {
		return viewCartButton;
	}

	public WebElement getAddCartButton() {
		return addCartButton;
	}

	public WebElement getWishlistIcon() {
		return wishlistIcon;
	}
	
	

	public WebElement getBuyNowButton() {
		return buyNowButton;
	}

	public WebElement getCloseMessageIcon() {
		return closeMessageIcon;
	}

	public WebElement getCopyLinkIcon() {
		return copyLinkIcon;
	}

	public WebElement getConfirmMessage() {
		return confirmMessage;
	}

	public void viewCart() {
		
		HomePage hp = new HomePage(driver);

		hp.getCartIcon().click();

		viewCartButton.click();

	}

	public void verifyWishlistMessageAndClose() {
		
		wishlistIcon.click();

		Assert.assertTrue(confirmMessage.isDisplayed(), "Product is Added to the wishlist");

		closeMessageIcon.click();

	}

}
