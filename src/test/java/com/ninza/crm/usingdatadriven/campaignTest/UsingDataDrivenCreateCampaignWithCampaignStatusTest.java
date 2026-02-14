package com.ninza.crm.usingdatadriven.campaignTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingDataDrivenCreateCampaignWithCampaignStatusTest {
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
		
		//to avoid the chrome browser change password pop up
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		//read data from common data 
		FileInputStream fis1=new FileInputStream("./src/main/resources/CommonDataNinzaCRM.Properties");
		Properties pobj=new Properties();
		pobj.load(fis1);
		
		String browser = pobj.getProperty("browser");
		String url = pobj.getProperty("url");
		String username = pobj.getProperty("username");
		String password = pobj.getProperty("password");
		
		
		//launch browser 
		WebDriver driver;
		if(browser.equals("Chrome"))
		{
			driver=new ChromeDriver(settings);
		}
		else if(browser.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if( browser.equals("Edge"))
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
		
		//Enter Campaign Name, Campaign Status, Target Size
		//generate random names for campaign 
		//this means generate a random string where all special char are replaced by space and all numbers also are replaced where the string length is 5 
		String randomString =UUID.randomUUID().toString().replace("-", "").replaceAll("[0-9]", "").substring(0, 5);
		
		//read data from Excel
		FileInputStream fis2=new FileInputStream("./src/test/resources/NinzaExcelData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet("campaign");
		String campaignName = sh.getRow(1).getCell(2).getStringCellValue()+randomString;
		String tarSize = sh.getRow(1).getCell(3).getStringCellValue();
		String status = sh.getRow(4).getCell(3).getStringCellValue();
		
		driver.findElement(By.name("campaignName")).sendKeys(campaignName);
		driver.findElement(By.name("campaignStatus")).sendKeys(status);
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.getSize();
		targetSize.sendKeys(tarSize);
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//Capture the success message
		WebElement successmsg = driver.findElement(By.xpath("//div[@class='Toastify__toast-body']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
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
