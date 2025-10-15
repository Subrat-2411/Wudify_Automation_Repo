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
import com.ecommerce.objectRepository.LoginPage;
@Listeners(ListenerUtility.class)
public class VerifyLogoutTest extends BaseClass{

	
	@Test
	public void verifyLogOutTest()
	{
		UtilityClassObject.getTest().log(Status.PASS, "Navigate to Profile Section and Click on Logout link");
		
		HomePage hp=new HomePage(driver);
		
		hp.logout();
		
		UtilityClassObject.getTest().log(Status.PASS, "Loggged out Successfully");
		
		LoginPage lp=new LoginPage(driver);
		
		Assert.assertTrue(lp.getHeaderText().getText().equalsIgnoreCase("Sign in to your account"),"Login Page is not Displayed.");
		
		Reporter.log("Login Page is Displayed.", true);
		
		UtilityClassObject.getTest().log(Status.PASS, "Login Page is Displayed.");
		
	}
}
