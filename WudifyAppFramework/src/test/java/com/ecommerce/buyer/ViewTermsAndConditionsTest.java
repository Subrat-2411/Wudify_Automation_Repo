package com.ecommerce.buyer;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ecommerce.baseTest.BaseClass;
import com.ecommerce.generic.listenerUtility.ListenerUtility;
import com.ecommerce.generic.objectUtility.UtilityClassObject;
import com.ecommerce.objectRepository.HomePage;
import com.ecommerce.objectRepository.TermsAndConditionsPage;
@Listeners(ListenerUtility.class)
public class ViewTermsAndConditionsTest extends BaseClass{

	@Test
	public void viewTermsAndConditionsTest() throws InterruptedException
	{
		
        UtilityClassObject.getTest().log(Status.PASS, "Navigate to Terms & Conditions");
		
		HomePage hp=new HomePage(driver);
		
		wutil.scrollPage(driver,hp.getTermsAndConditionsLink());
		
		Thread.sleep(2000);
		
		hp.getTermsAndConditionsLink().click();
		
		TermsAndConditionsPage tp=new TermsAndConditionsPage(driver);
		
		Assert.assertTrue(tp.getHeaderText().getText().contains("Terms & Conditions"),"Terms & Conditions Page is not displayed.");
		
		Thread.sleep(2000);
		
		UtilityClassObject.getTest().log(Status.PASS, "Terms & Conditions Page is Displayed.");
		
		Reporter.log("Terms & Conditions Page is Displayed.", true);
	}
}
