package com.ecommerce.baseTest;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

//import org.testng.annotations.Optional;
import com.ecommerce.generic.WebDriverUtility.WebDriverUtility;
import com.ecommerce.generic.databaseUtility.DataBaseUtility;
import com.ecommerce.generic.fileUtility.FileUtility;
import com.ecommerce.generic.objectUtility.UtilityClassObject;
import com.ecommerce.objectRepository.HomePage;
import com.ecommerce.objectRepository.LoginPage;
import com.ecommerce.objectRepository.WelcomePage;

public class BaseClass {

	public FileUtility futil=new FileUtility();
	
	public WebDriverUtility wutil=new WebDriverUtility();
	
	public DataBaseUtility dutil=new DataBaseUtility();
	
	
	public WebDriver driver=null;
	
	public static WebDriver sdriver=null;
	
//	public static WebDriver sdriver=null;
	
	@BeforeSuite(groups = {"RegressionTest","SmokeTest"})
	public void reportConfiguration() throws SQLException
	{
		System.out.println("report Configuration");
		dutil.getDBConnection();
		
		
	}
	
	@BeforeTest
	public void beforeTest()
	{
		//System.out.println("Running before <test> tag ");
	}
	
	@Parameters("browser")
	@BeforeClass(groups = {"RegressionTest","SmokeTest"})
	public void openBrowser(/*@Optional("chrome")String browser*/) throws IOException
	//public void test(@Optional("chrome")String browser,@Optional("https://")String browserurl)
	{
		String browser = futil.getDataFromPropertyFile("browser");
		
//		String browSer=browser;
		

		if(browser.equals("chrome"))
			driver=new ChromeDriver();
		
		else if(browser.equals("firefox"))
			driver=new FirefoxDriver();
		
		else if(browser.equals("edge"))
			driver=new EdgeDriver();
		
		else if(browser.equals("safari"))
			driver=new SafariDriver();
		
		else
			driver=new ChromeDriver();
		UtilityClassObject.setDriver(driver);
		
		sdriver=driver;
		
		wutil.maximizeWindow(driver);

		
		wutil.implicitWait(driver);
			
		driver.get(futil.getDataFromPropertyFile("url"));
		
	}
	
	@BeforeMethod(groups = {"RegressionTest","SmokeTest"})
	public void login() throws IOException
	{
		WelcomePage wp=new WelcomePage(driver);
		
		wp.getLoginLink().click();
		
		LoginPage lp=new LoginPage(driver);
		
		lp.login();
	}
	
	@AfterMethod(groups = {"RegressionTest","SmokeTest"})
	public void logOut() throws InterruptedException
	{
		HomePage hp=new HomePage(driver);
		
		
		hp.logout();
		
	}
	
	@AfterClass(groups = {"RegressionTest","SmokeTest"})
	public void closeBrowser()
	{
		driver.quit();
	}
	
	@AfterSuite(groups = {"RegressionTest","SmokeTest"})
	public void reportBackUp() throws SQLException
	{
		System.out.println("report backup is done");
		dutil.closeConnection();
	}
}
