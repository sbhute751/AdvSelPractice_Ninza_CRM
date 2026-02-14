package com.ninza.crm.usingutilities.campaignTest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;

public class UsingUtilityCreateCampaignTest {
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		//Create Campaign
		//-->Login to Ninza CRM 
		//--> Click on Create Campaign 
		//--> Enter Campaign Name, Target Size 
		//--> Click on Create Campaign Button 
		//--> Capture the success message 
		//--> Verify that campaign is created 
		//--> Logout of the application
		
		//url: http://49.249.28.218:8098/
		//UN: rmgyantra PWD: rmgy@9999
		
		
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
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
	
		//click on campaign link
		driver.findElement(By.linkText("Campaigns")).click();
		
		//verify if the user navigated to campaigns page 
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("campaigns"));
		System.out.println("Navigated to Campaigns");
		
		//click on create campaign button
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		
		//Enter name and Target size
		//read the campaign name from excel
		String campname = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		int randomNum = jutil.toGetRandomNumber();
		System.out.println(randomNum);
		driver.findElement(By.name("campaignName")).sendKeys(campname+randomNum);
		//read the target value from excel
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		WebElement targetSize=driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys(target);
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']"));
		
		//capture the success msg 
		WebElement successmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		//wait.until(ExpectedConditions.visibilityOf(successmsg)).getText();
		wutil.waitForVisibilityOfElement(successmsg, driver);
		System.out.println(successmsg);
		
		//logout of the application 
		WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wutil.mouseHoverOnWebElement(driver, usericon);
		WebElement logout=driver.findElement(By.xpath("//div[text()='Logout ']"));
		wutil.mouseHoverOnWebElement(driver,logout);
		
		
	}


}
