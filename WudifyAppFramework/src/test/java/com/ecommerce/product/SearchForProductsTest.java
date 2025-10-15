package com.ecommerce.product;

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

@Listeners(ListenerUtility.class)
public class SearchForProductsTest extends BaseClass {

	@Test
	public void searchProductTest() throws IOException {
		ExcelUtility eutil = new ExcelUtility();

		String itemName = eutil.getDataFromExcel("product", 1, 0);

		String productName = eutil.getDataFromExcel("Product", 1, 1);

		HomePage hp = new HomePage(driver);

		UtilityClassObject.getTest().log(Status.PASS, "Searching a Product");

		hp.getSearchTextField().sendKeys(itemName, Keys.ENTER);

		UtilityClassObject.getTest().log(Status.PASS, "Clicking on a Product");

		driver.findElement(By.xpath("//p[text()='" + productName + "']")).click();

		Assert.assertEquals(driver.findElement(By.xpath(
				"//img[@alt='product']/ancestor::div[@class='w-1/2 max-md:w-full']/following-sibling::div/descendant::h3"))
				.getText(), productName, "Product is not displayed.");

		UtilityClassObject.getTest().log(Status.PASS, "Product is displayed.");

		Reporter.log("Product is displayed.", true);
	}
}
