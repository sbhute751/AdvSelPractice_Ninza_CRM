package com.ninza.crm.usingdatadriven.campaignTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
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

public class UsingDataDrivenTestCreateCampaignTest {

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
			//ChromeOptions settings = new ChromeOptions();
			//Map<String, Object> prefs= new HashMap<>();
			//prefs.put("profile.password_manager_leak_detection", false);
			//settings.setExperimentalOption("prefs", prefs);
			
			//Read data from properties file 
			FileInputStream fis= new FileInputStream("./src/main/resources/CommonDataNinzaCRM.Properties");
			Properties pobj=new Properties();
			pobj.load(fis);
			String browser = pobj.getProperty("browser");
			String url = pobj.getProperty("url");
			String username = pobj.getProperty("username");
			String password = pobj.getProperty("password");
			
			//launch empty browser 
			//WebDriver driver = new ChromeDriver();
			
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
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			//navigate to the Ninza CRM application
			driver.get(url);
			
			//login to NInza Crm
			driver.findElement(By.id("username")).sendKeys(username);
			driver.findElement(By.id("inputPassword")).sendKeys(password);
			driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
		
			
			//click on campaign link
			driver.findElement(By.linkText("Campaigns")).click();
			
			//verify if the user navigated to campaigns page 
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.urlContains("campaigns"));
			System.out.println("Navigated to Campaigns");
			
			//click on create campaign button
			driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
			
			//Read data from Excel
			//FileInputStream statement is already written above so not repeating again 
			Workbook wb=WorkbookFactory.create(fis);
			String campName = wb.getSheet("camapaign").getRow(1).getCell(2).getStringCellValue();
			wb.close();
			
			//Enter name and Target size
			driver.findElement(By.name("campaignName")).sendKeys(campName);
			driver.findElement(By.name("targetSize")).sendKeys("2");
			
			//click on create campaign button 
			driver.findElement(By.xpath("//button[text()='Create Campaign']"));
			
			//capture the success msg 
			WebElement successmsg = driver.findElement(By.xpath("//div[@role='alert']"));
			wait.until(ExpectedConditions.visibilityOf(successmsg)).getText();
			System.out.println(successmsg);
			
			//logout of the application 
			WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
			Actions actions=new Actions(driver);
			actions.moveToElement(usericon).click().perform();
		}


}
