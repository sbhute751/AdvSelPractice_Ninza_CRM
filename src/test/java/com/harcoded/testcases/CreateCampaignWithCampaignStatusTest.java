package com.harcoded.testcases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithCampaignStatusTest {

	public static void main(String[] args) {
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
		
		//launch an empty browser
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
		
		//Enter Campaign Name, Campaign Status, Target Size
		driver.findElement(By.name("campaignName")).sendKeys("TestCamp");
		driver.findElement(By.name("campaignStatus")).sendKeys("Disabled");
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.getSize();
		targetSize.sendKeys("15");
		
		//click on create campaign button 
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//Capture the success message
		WebElement successmsg = driver.findElement(By.xpath("//div[@class='Toastify__toast-body']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
		System.out.println(successmsg);
		String msg = successmsg.getText();
		
		//Verify that campaign is created
		if(msg.contains("TestCamp"))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("campaign not created");
		}


	}

}
