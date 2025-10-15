package com.ecommerce.buyer;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.Reporter;

import com.aventstack.extentreports.Status;
import com.ecommerce.baseTest.BaseClass;
import com.ecommerce.generic.listenerUtility.ListenerUtility;
import com.ecommerce.generic.objectUtility.UtilityClassObject;
import com.ecommerce.objectRepository.FAQPage;
import com.ecommerce.objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class ViewFAQTest extends BaseClass{

	@Test
	public void viewFAQTest() throws InterruptedException
	{
		
		UtilityClassObject.getTest().log(Status.PASS, "Navigate to FAQ Section");
		
		HomePage hp=new HomePage(driver);
		
		wutil.scrollPage(driver,hp.getFAQLink());
		
		Thread.sleep(2000);
		
		hp.getFAQLink().click();
		
		FAQPage fp=new FAQPage(driver);
		
		Assert.assertTrue(fp.getHeaderText().getText().equals("Frequently Asked Questions"),"FAQ Page is not displayed.");
		
		Thread.sleep(2000);
		
		UtilityClassObject.getTest().log(Status.PASS, "FAQ Page is Displayed.");
		
		Reporter.log("FAQ Page is Displayed.", true);
		
	}
}
