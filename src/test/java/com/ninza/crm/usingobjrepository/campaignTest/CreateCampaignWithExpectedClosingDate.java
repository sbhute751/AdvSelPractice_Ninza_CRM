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

import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;
import com.objectRepositories.CampaignPage;
import com.objectRepositories.HomePage;
import com.objectRepositories.LoginPage;

public class CreateCampaignWithExpectedClosingDate {
	
	public static void main(String[] args) throws Throwable {
		
		//Avoid change password browser popup 
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		PropertiesFileUtility putil=new PropertiesFileUtility();
		JavaUtility jutil=new JavaUtility();
		ExcelUtility eutil=new ExcelUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		
		//Read data from properties file 
		String browser = putil.toReadDataFromPropertiesFile("browser");
		String url = putil.toReadDataFromPropertiesFile("url");
		String username = putil.toReadDataFromPropertiesFile("username");
		String password = putil.toReadDataFromPropertiesFile("password");
		
		//launch empty browser 
		WebDriver driver;
		if(browser.equals("chrome"))
		{
			driver= new ChromeDriver();
		}
		else if (browser.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else if(browser.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		wutil.waitForPageToLoad(driver);
		
		//navigate to the Ninza CRM application
		driver.get(url);
		
		//login to NInza Crm using object repository
		LoginPage lp=new LoginPage(driver);
		lp.getUsernameTF().sendKeys(username);
		lp.getPasswordTF().sendKeys(password);
		lp.getSignInButton().click();
	
		
		//click on campaign link using object repository, all the links and buttons on hpme page is saved in Homepage 
		HomePage hp =new HomePage(driver);
		hp.getCampaign().click();
		
		//click on create campaign button
		hp.getCreateCampaignBtn().click();
		
		//Read data from Excel
		//FileInputStream statement is already written above so not repeating again 
		String campName = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		String randomName = jutil.toGetRandomString();
		//Enter name using object repository
		CampaignPage cp=new CampaignPage(driver);
		cp.getCampignNameTF().sendKeys(campName+randomName);
		
		//Target size
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		cp.getTargetSizeTF().sendKeys(target);
		
		//select the expected closing date 
		WebElement expClosingDate = cp.getExptCloseDateTF();
		String reqDate = jutil.toGetExpectedDate(20);
		wutil.passInput(driver, expClosingDate, reqDate);
		
		//click on create campaign button 
		cp.getCreateCampaignBtn().click();
		
		//capture the toaster msg 
		WebElement toasterMsg = cp.getToasterMsg();
		wutil.waitForVisibilityOfElement(toasterMsg, driver);
		System.out.println(toasterMsg);
		
		//close the toaster msg
		cp.getCloseToasterMsg().click();
		
		//logout of the application  													//CHECK THIS AGAIN 
		WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wutil.mouseHoverOnWebElement(driver, usericon);
		WebElement logout= hp.getLogout();
		wutil.mouseHoverOnWebElement(driver, logout);
		
	}

}
