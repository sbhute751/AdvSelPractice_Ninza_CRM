package com.ninza.crm.usingutilities.campaignTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;

public class UsingUtilityCreateCampaignWithCampaignStatusTest {
	
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		//Que	
		//2. Create Campaign with campaign status
		//Login to Ninza CRM
		//Click on Create Campaign
		//Enter Campaign Name, Campaign Status, Target Size
		//Click on Create Campaign Button
		//Capture the success message
		//Verify that campaign is created
		//Logout of the application
		
		//url: http://49.249.28.218:8098/
		//UN: rmgyantra PWD: rmgy@9999
		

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
		
		
		//login to NInza Crm
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
			
				
		//click on campaign link
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		
		//Enter Campaign Name, Campaign Status, Target Size
		String campaignName = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		String randomName = jutil.toGetRandomString();
		driver.findElement(By.name("campaignName")).sendKeys(campaignName+randomName);
		
		String status = eutil.toReadDataFromExcelFile("campaign", 4, 3);
		driver.findElement(By.name("campaignStatus")).sendKeys(status);
		
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys(target);
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//Capture the success message
		WebElement successmsg = driver.findElement(By.xpath("//div[@class='Toastify__toast-body']"));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wutil.waitForVisibilityOfElement(successmsg, driver);
		System.out.println(successmsg);
		String msg = successmsg.getText();
		
		//Verify that campaign is created
		if(msg.contains(campaignName))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("campaign not created");
		}


	}


}
