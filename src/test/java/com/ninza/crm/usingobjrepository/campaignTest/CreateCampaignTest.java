package com.ninza.crm.usingobjrepository.campaignTest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;
import com.objectRepositories.CampaignPage;
import com.objectRepositories.HomePage;
import com.objectRepositories.LoginPage;

public class CreateCampaignTest {
	public static void main(String[] args) throws Throwable {
			
		//to avoid the chrome browser change password pop up
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		PropertiesFileUtility putil= new PropertiesFileUtility();
		ExcelUtility eutil=new ExcelUtility();
		JavaUtility jutil = new JavaUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		String BROWSER = putil.toReadDataFromPropertiesFile("browser");
		String URL = putil.toReadDataFromPropertiesFile("url");
		String USERNAME = putil.toReadDataFromPropertiesFile("username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("password");
		
		WebDriver driver;
		if(BROWSER.equals("chrome"))
		{
			driver= new ChromeDriver();
		}
		else if (BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		wutil.waitForPageToLoad(driver); //call the webdriver utility to read the implicit wait
		
		//navigate to the Ninza CRM application
		driver.get(URL);
		
		//login to NInza Crm
		LoginPage lp=new LoginPage(driver); //login webelements are stored in login page 
		lp.getUsernameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getSignInButton().click();
	
		//click on campaign link
		HomePage hp=new HomePage(driver); //once the user logs in, navigated to home page -> all the links n webelements present on the homepage are stored in homepage 
		hp.getCampaign().click();
		
		//verify if the user navigated to campaigns page 
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("campaigns"));
		System.out.println("Navigated to Campaigns");
		
		//click on create campaign button
		hp.getCreateCampaignBtn().click();
		
		//Enter name and Target size
		//read the campaign name from excel
		CampaignPage cp=new CampaignPage(driver); //all webelements present on the create campaign page are stored in campaign page 
		String campname = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		String randomName = jutil.toGetRandomString();
		cp.getCampignNameTF().sendKeys(campname+randomName);
		//read the target value from excel
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		WebElement targetSize=cp.getTargetSizeTF();
		targetSize.clear();
		targetSize.sendKeys(target);
		
		//click on create campaign button 
		cp.getCreateCampaignBtn();
		
		//capture the toaster msg 
		WebElement toasterMsg = cp.getToasterMsg();
		//wait.until(ExpectedConditions.visibilityOf(toasterMsg)).getText();
		wutil.waitForVisibilityOfElement(toasterMsg, driver);
		System.out.println(toasterMsg);
		
		//logout of the application 
		WebElement usericon = hp.getUserIcon();
		wutil.mouseHoverOnWebElement(driver, usericon);
		WebElement logout=hp.getLogout();
		wutil.mouseHoverOnWebElement(driver,logout);

}
}