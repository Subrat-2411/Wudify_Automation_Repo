package com.ecommerce.login;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ecommerce.baseTest.BaseClass;
import com.ecommerce.generic.listenerUtility.ListenerUtility;
import com.ecommerce.generic.objectUtility.UtilityClassObject;

@Listeners(ListenerUtility.class)
public class VerifyLoginTest extends BaseClass {

	@Test
	public void verifyLoginTest()
	{
		
		UtilityClassObject.test.get().log(Status.INFO,"Logged in Successfully");
		
		Reporter.log("Logged in Successfully", true);
	}
}
