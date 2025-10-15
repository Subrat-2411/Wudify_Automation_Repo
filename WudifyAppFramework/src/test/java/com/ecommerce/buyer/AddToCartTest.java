package com.ecommerce.buyer;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.Reporter;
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
public class AddToCartTest extends BaseClass{

	
	@Test
	public void addToCartTest() throws IOException, InterruptedException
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
		
		UtilityClassObject.getTest().log(Status.PASS, "Adding Product to the Cart");
		
		pp.getAddCartButton().click();
		
		pp.viewCart();
		
		Thread.sleep(2000);
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='flex flex-col justify-around']/p")).getText(),productName,"Product is not added to the Cart Successfully");
		
		Reporter.log("Product is added to the Cart Successfully",true);
		
		UtilityClassObject.getTest().log(Status.PASS, "Product is added to the Cart Successfully");

	}
		
}
