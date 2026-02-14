package com.ninza.crm.usingdatadriven.campaignTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class UsingDataDrivenCreateCampaignWithExpectedClosingDate {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		//3. Create Campaign with expected close date
		//Login to Ninza CRM --> 
		//Click on Create Campaign --> 
		//Enter Campaign Name, Campaign Status, Target Size, and Expected Close Date --> 
		//Click on Create Campaign Button --> 
		//Capture the success message --> 
		//Verify that campaign is created --> 
		//Logout of the application 
		
		//to avoid change password pop up of chrome browser 
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		//Read data from commonData
		FileInputStream fis1=new FileInputStream("./src/main/resources/CommonDataNinzaCRM.Properties");
		Properties pobj=new Properties();
		pobj.load(fis1);
		
		String browser = pobj.getProperty("browser");
		String url = pobj.getProperty("url");
		String username = pobj.getProperty("username");
		String password = pobj.getProperty("password");
		
		WebDriver driver;
		if(browser.equals("Chrome"))
		{
			driver=new ChromeDriver(settings);
		}
		else if(browser.equals("Firefox"))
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//go to the application url
		driver.get(url);
				
				
		//login to NInza Crm
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
					
						
		//click on campaign link
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		
		//Enter Campaign Name, Campaign Status, Target Size, and Expected Close Date -->
		//read data from excel
		//generate random name for campaign
		String randomString=UUID.randomUUID().toString().replace("-", "").replaceAll("[0-9]", "").substring(0, 5);
		
		FileInputStream fis2 = new FileInputStream("./src/test/resources/NinzaExcelData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet("campaign");
		String campaignName = sh.getRow(1).getCell(2).getStringCellValue()+randomString;
		driver.findElement(By.name("campaignName")).sendKeys(campaignName);
		
		String status = sh.getRow(4).getCell(3).getStringCellValue();
		driver.findElement(By.name("campaignStatus")).sendKeys(status);
		
		String tarSize = sh.getRow(1).getCell(3).getStringCellValue();
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys(tarSize);
		
		//choose the expected closing date 
		String expDate = sh.getRow(7).getCell(3).getStringCellValue();                                   //error 
		int expDate1=Integer.parseInt(expDate);
		Date date=new Date();   // holds the current date and time of the system
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");   //converts date to string
		sim.format(date);   //formats the current date 
		Calendar cal= sim.getCalendar();  //holds the current date 
		cal.add(Calendar.DAY_OF_MONTH, expDate1);  //adds 30 days to the current date
		String reqDate=sim.format(cal.getTime()); //converts updated date back to string format 
		driver.findElement(By.name("expectedCloseDate")).sendKeys(reqDate);
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//Capture the success message
		WebElement successmsg = driver.findElement(By.className("Toastify__toast-body"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
		String msg = successmsg.getText();
		System.out.println(msg);
		
		//Verify that campaign is created 
		if(msg.contains(campaignName))
		{
			System.out.println("Campaign created successfully");
		}
		else
		{
			System.out.println("campaign creation failed ");
		}
		
		//logout of the application 
		Actions action = new Actions(driver);
		WebElement usericon = driver.findElement(By.className("user-icon"));
		action.moveToElement(usericon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();

	}
}
