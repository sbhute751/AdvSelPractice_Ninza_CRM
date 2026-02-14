package com.harcoded.testcases;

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

public class CreateCampaignWithExpectedClosingDate {

	public static void main(String[] args) {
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
		
		//launch empty browser
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//go to the application url
		driver.get("http://49.249.28.218:8098/");
				
				
		//login to NInza Crm
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
					
						
		//click on campaign link
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		
		//Enter Campaign Name, Campaign Status, Target Size, and Expected Close Date -->
		driver.findElement(By.name("campaignName")).sendKeys("CTest");
		driver.findElement(By.name("campaignStatus")).sendKeys("Disabled");
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.getSize();
		targetSize.sendKeys("15");
		driver.findElement(By.name("expectedCloseDate")).sendKeys("02-02-2026");
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//Capture the success message
		WebElement successmsg = driver.findElement(By.className("Toastify__toast-body"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
		String msg = successmsg.getText();
		System.out.println(msg);
		
		//Verify that campaign is created 
		if(msg.contains("CTest"))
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
