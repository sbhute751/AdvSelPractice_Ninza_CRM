package com.ninza.crm.usingutilities.campaignTest;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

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

public class UsingUtilityCreateCampaignWithExpectedClosingDate {
	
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
		
		//login to NInza Crm
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
	
		
		//click on campaign link
		driver.findElement(By.linkText("Campaigns")).click();
		
		//verify if the user navigated to campaigns page 
		//wutil.validateNavigation("Campaign", driver);
		//System.out.println("Navigated to Campaigns");
		
		//click on create campaign button
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		
		//Read data from Excel
		//FileInputStream statement is already written above so not repeating again 
		String campName = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		String randomName = jutil.toGetRandomString();
		//Enter name 
		driver.findElement(By.name("campaignName")).sendKeys(campName+randomName);
		
		//Target size
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		driver.findElement(By.name("targetSize")).sendKeys(target);
		
		//choose the expected closing date 
		//String expDate = sh.getRow(7).getCell(3).getStringCellValue();                                       //error 
		//int expDate1=Integer.parseInt(expDate);
		//Date date=new Date();   // holds the current date and time of the system
		//SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");   //converts date to string
		//sim.format(date);   //formats the current date 
		//Calendar cal= sim.getCalendar();  //holds the current date 
		//cal.add(Calendar.DAY_OF_MONTH, expDate1);  //adds 30 days to the current date
		//String reqDate=sim.format(cal.getTime()); //converts updated date back to string format 
		WebElement expClosingDate = driver.findElement(By.name("expectedCloseDate"));
		String reqDate = jutil.toGetExpectedDate(20);
		wutil.passInput(driver, expClosingDate, reqDate);
		
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//capture the success msg 
		WebElement successmsg = driver.findElement(By.className("Toastify__toast-body"));
		wutil.waitForVisibilityOfElement(successmsg, driver);
		System.out.println(successmsg);
		
		//logout of the application 
		WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wutil.mouseHoverOnWebElement(driver, usericon);
		WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));                        //check this code again , not logging out 
		wutil.mouseHoverOnWebElement(driver, logout);
		
	}

}
