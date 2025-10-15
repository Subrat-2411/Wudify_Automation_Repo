package com.ecommerce.buyer;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ecommerce.baseTest.BaseClass;
import com.ecommerce.generic.fileUtility.ExcelUtility;
import com.ecommerce.generic.listenerUtility.ListenerUtility;
import com.ecommerce.generic.objectUtility.UtilityClassObject;
import com.ecommerce.objectRepository.HomePage;
import com.ecommerce.objectRepository.ProfilePage;
@Listeners(ListenerUtility.class)
public class UpdateProfileTest extends BaseClass{

	
	@Test
	public void updateProfileTest() throws IOException, InterruptedException
	{
		ExcelUtility eutil=new ExcelUtility();
		
		String firstName=eutil.getDataFromExcel("Profile", 1, 0);
		
//		String lastName=eutil.getDataFromExcel("Profile", 1, 1);
//		
//		String email=eutil.getDataFromExcel("Profile", 1, 2);
//		
//		String phonenumber=eutil.getDataFromExcel("Profile", 1, 3);
		
		HomePage hp=new HomePage(driver);
		
		UtilityClassObject.getTest().log(Status.PASS, "Navigate to Profile Section");
		
		hp.navigateProfile();
		
		ProfilePage pp=new ProfilePage(driver);
		
		UtilityClassObject.getTest().log(Status.PASS, "Updating the Profile");
		
		pp.updateProfile(firstName);
		
		UtilityClassObject.getTest().log(Status.PASS, "Profile is Updated");
		
		
	}
}
