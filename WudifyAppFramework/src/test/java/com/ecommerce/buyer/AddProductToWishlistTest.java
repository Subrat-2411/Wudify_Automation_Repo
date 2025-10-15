package com.ecommerce.buyer;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ecommerce.baseTest.BaseClass;
import com.ecommerce.generic.fileUtility.ExcelUtility;
import com.ecommerce.generic.listenerUtility.ListenerUtility;
import com.ecommerce.generic.objectUtility.UtilityClassObject;
import com.ecommerce.objectRepository.HomePage;
import com.ecommerce.objectRepository.ProductPage;
@Listeners(ListenerUtility.class)
public class AddProductToWishlistTest extends BaseClass{

	
	@Test
	public void addProductToWishlistTest() throws IOException, InterruptedException
	{
        ExcelUtility eutil=new ExcelUtility();
		
		
		String itemName=eutil.getDataFromExcel("product", 1, 0);
		
		String productName=eutil.getDataFromExcel("Product",1,1);
		
		HomePage hp=new HomePage(driver);
		
		UtilityClassObject.getTest().log(Status.PASS, "Searching a Product");
		
		Thread.sleep(3000);
		
		hp.getSearchTextField().sendKeys(itemName,Keys.ENTER);
		
		UtilityClassObject.getTest().log(Status.PASS, "Clicking on a Product");
		
		driver.findElement(By.xpath("//p[text()='"+productName+"']")).click();
		
		Thread.sleep(3000);
		
		ProductPage pp=new ProductPage(driver);
		
		UtilityClassObject.getTest().log(Status.PASS, "Adding Product to the Wishlist");
		
		pp.verifyWishlistMessageAndClose();
		
		pp.getSavedItemsIcon().click();
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='flex flex-col gap-2']/a")).getText(), productName, "The Product is not displayed in the Saved Items Section.");
		
		UtilityClassObject.getTest().log(Status.PASS, "The Product is displayed in the Saved Items Section.");

		
	}
}
