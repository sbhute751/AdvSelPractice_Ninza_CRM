package com.ninza.crm.usingobjrepository.campaignTest;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;
import com.objectRepositories.CampaignPage;
import com.objectRepositories.HomePage;
import com.objectRepositories.LoginPage;

public class CreateCamapignWithCampaignStatusTest {
	
	public static void main(String[] args) throws Throwable {
		
		//to avoid chrome change password pop up
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		PropertiesFileUtility putil=new PropertiesFileUtility();
		JavaUtility jutil=new JavaUtility();
		ExcelUtility eutil=new ExcelUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		String browser = putil.toReadDataFromPropertiesFile("browser");
		String url=putil.toReadDataFromPropertiesFile("url");
		String username=putil.toReadDataFromPropertiesFile("username");
		String password=putil.toReadDataFromPropertiesFile("password");
		
		
		//launch an empty browser
		WebDriver driver ;
		if(browser.equals("Chrome"))
		{
			driver=new ChromeDriver(settings);
		}
		else if (browser.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browser.equals("Edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver(settings);
		}
		driver.manage().window().maximize();
		wutil.waitForPageToLoad(driver);
		
		//go to the application url
		driver.get(url);
		
		
		//login to NInza Crm using object repository
		LoginPage lp=new LoginPage(driver);
		lp.getUsernameTF().sendKeys(username);
		lp.getPasswordTF().sendKeys(password);
		lp.getSignInButton().click();
			
				
		//click on campaign link using object repository
		HomePage hp=new HomePage(driver);  // all the diff links and user_icon, logout are stored in the home page repository 
		hp.getCampaign().click();
		
		//click on create campaign button 
		hp.getCreateCampaignBtn().click();
		
		//Enter Campaign Name, Campaign Status, Target Size using object repository
		//all web elements of the create campaign page are stored in campaign page 
		CampaignPage cp=new CampaignPage(driver); // create an object of the campaign page , replace all driver.findElement by cp.getField_name
		//cp here is the reference variable of the object of campaign page created 
		String campaignName = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		String randomName = jutil.toGetRandomString();
		cp.getCampignNameTF().sendKeys(campaignName+randomName);
		
		String status = eutil.toReadDataFromExcelFile("campaign", 4, 3);
		cp.getCampignStatusTF().sendKeys(status);
		
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		WebElement targetSize = cp.getTargetSizeTF();
		targetSize.clear();
		targetSize.sendKeys(target);
		
		//click on create campaign button 
		cp.getCreateCampaignBtn().click();
		
		//Capture the toaster message
		WebElement toasterMsg = cp.getToasterMsg();
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wutil.waitForVisibilityOfElement(toasterMsg, driver);
		System.out.println(toasterMsg);
		String msg = toasterMsg.getText();
		
		//Verify that campaign is created
		if(msg.contains(campaignName))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("campaign not created");
		}
		
		cp.getCloseToasterMsg().click(); // close the toaster msg 
		
		//logout of the application 
		WebElement usericon = hp.getUserIcon();
		wutil.mouseHoverOnWebElement(driver, usericon);
		WebElement logout=hp.getLogout();
		wutil.mouseHoverOnWebElement(driver, logout);   //check the logout code , din logout rest all worked fine 


	}

}
