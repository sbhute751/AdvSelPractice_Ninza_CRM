package com.baseTest;
	
	import java.util.HashMap;
	import java.util.Map;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.genericUtilities.PropertiesFileUtility;
	import com.genericUtilities.WebDriverUtility;
import com.listernersUtility.ListernersImplementation;
import com.objectRepositories.HomePage;
	import com.objectRepositories.LoginPage;

	public class BaseClass {
		
		public WebDriver driver= null;
		public static WebDriver sdriver; //only for listerners 
		public PropertiesFileUtility putil= new PropertiesFileUtility();
		public WebDriverUtility wutil=new WebDriverUtility();
		
		@BeforeSuite(groups = {"smoke","regression"})
		public void beforeSuite()
		{
			Reporter.log("DB open", true);
		}
		
		//@Parameters("BROWSER") //browser names eg Chrome, Firefox etc same value i.e the case in which it is written should be passed in value field in parallel execution 
		@BeforeClass(groups = {"smoke","regression"})
		public void beforeclass() throws Throwable // mention this "String BROWSER" in before class bracket while executing parallel execution 
		{
			//String BROWSER = putil.toReadDataFromPropertiesFile("browser"); //When doing parallel execution comment reading broswer from properties file in baseclass and add a parameter tag with browser and add string paramenter in the method
			//while reading data from cmd comment the above line of reading data from properties file and add 
			String BROWSER = System.getProperty("Browser"); //for reading browser from cmd
			
			if(BROWSER.equals("Chrome"))
			{
				ChromeOptions settings=new ChromeOptions();
				Map<String, Object> prefs= new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				settings.setExperimentalOption("prefs", prefs);
				driver= new ChromeDriver(settings);
			}
			else if (BROWSER.equals("Edge"))
			{
				driver=new EdgeDriver();
			}
			else if(BROWSER.equals("Firefox"))
			{
				driver=new FirefoxDriver();
			}
			else
			{
				driver=new EdgeDriver();
			}
			
			sdriver=driver;
			Reporter.log("launching browser", true);
		}
		
		@BeforeMethod (groups = {"smoke","regression"})
		public void beforeMethod() throws Throwable
		{
			String URL = putil.toReadDataFromPropertiesFile("url");
			String USERNAME = putil.toReadDataFromPropertiesFile("username");
			String PASSWORD = putil.toReadDataFromPropertiesFile("password");
			
			driver.manage().window().maximize();
			wutil.waitForPageToLoad(driver); //call the webdriver utility to read the implicit wait
			
			//navigate to the Ninza CRM application
			driver.get(URL);
			
			//login to NInza Crm
			LoginPage lp=new LoginPage(driver); //login webelements are stored in login page 
			lp.getUsernameTF().sendKeys(USERNAME);
			lp.getPasswordTF().sendKeys(PASSWORD);
			lp.getSignInButton().click();
			Reporter.log("login",true);
		}
		
		
		@AfterMethod (groups = {"smoke","regression"})
		public void afterMethod()
		{
			HomePage hp=new HomePage(driver);
			//logout of the application 
			WebElement usericon = hp.getUserIcon();
			wutil.mouseHoverOnWebElement(driver, usericon);
			hp.getLogout().click();
			Reporter.log("logout", true);
		}
		
		@AfterClass (groups = {"smoke","regression"})
		public void afterClass()
		{
			driver.quit();
			Reporter.log("close browser", true);
		}
		
		
		@AfterSuite (groups = {"smoke","regression"})
		public void afterSuite()
		{
			Reporter.log("DB close",true);
		}

	}
