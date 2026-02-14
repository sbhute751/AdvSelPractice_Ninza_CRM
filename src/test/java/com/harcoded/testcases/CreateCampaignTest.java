package com.harcoded.testcases;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignTest {

	public static void main(String[] args) {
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
		settings.setExperimentalOption("prefs",prefs);
		
		//launch empty browser 
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to the Ninza CRM application
		driver.get("http://49.249.28.218:8098/");
		
		//login to NInza Crm
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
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
		driver.findElement(By.name("campaignName")).sendKeys("PracticeTest");
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys("21");
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//capture the success msg 
		WebElement successmsg = driver.findElement(By.xpath("//div[@class='Toastify__toast-body']"));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
		System.out.println(successmsg.getText());
		
		//logout of the application 
		WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions actions=new Actions(driver);
		actions.moveToElement(usericon).click().perform();
		WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
		actions.moveToElement(logout).click().perform();
		
		driver.quit();
	}

}
