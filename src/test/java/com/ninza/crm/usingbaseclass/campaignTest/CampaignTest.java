package com.ninza.crm.usingbaseclass.campaignTest;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.baseTest.BaseClass;
import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;
import com.objectRepositories.CampaignPage;
import com.objectRepositories.HomePage;
import com.objectRepositories.LoginPage;

@Listeners(com.listernersUtility.ListernersImplementation.class) // this is for 1 test case if you have 1000 tc, its recommended to write in your suite tc 
public class CampaignTest extends BaseClass{
	
	@Test(groups = "smoke")
	public void toCreateCampaignWithMandatoryFieldsTest() throws IOException,Throwable
	{
		
				ExcelUtility eutil=new ExcelUtility();
				JavaUtility jutil = new JavaUtility();
				
				//click on campaign link
				HomePage hp=new HomePage(driver); 
				hp.getCampaign().click();
				
				//verify if the user navigated to campaigns page 
				WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.urlContains("campaigns"));
				System.out.println("Navigated to Campaigns");
				
				//click on create campaign button
				hp.getCreateCampaignBtn().click();
				
				//Enter name and Target size
				//read the campaign name from excel
				CampaignPage cp=new CampaignPage(driver); 
				String campname = eutil.toReadDataFromExcelFile("campaign", 1, 2);
				String randomName = jutil.toGetRandomString();
				cp.getCampignNameTF().sendKeys(campname+randomName);
				//read the target value from excel
				String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
				WebElement targetSize=cp.getTargetSizeTF();
				targetSize.clear();
				targetSize.sendKeys(target);
				
				//click on create campaign button 
				cp.getCreateCampaignBtn().click();
				
				//capture the toaster msg 
				WebElement toasterMsg = cp.getToasterMsg();
				wutil.waitForVisibilityOfElement(toasterMsg, driver);
				System.out.println(toasterMsg);
				String msg = toasterMsg.getText();
				
				Assert.assertTrue(msg.contains(campname));
				
				cp.getCloseToasterMsg().click(); 
		
	}
	
	@Test(groups = "smoke")
	public void toCreateCampaignWithStatusTest()  throws IOException,Throwable
	{
				JavaUtility jutil=new JavaUtility();
				ExcelUtility eutil=new ExcelUtility();
						
				//click on campaign link using object repository
				HomePage hp=new HomePage(driver); 
				hp.getCampaign().click();
				
				//click on create campaign button 
				hp.getCreateCampaignBtn().click();
				
				
				CampaignPage cp=new CampaignPage(driver);
				String campaignName = eutil.toReadDataFromExcelFile("campaign", 1, 2);
				String randomName = jutil.toGetRandomString();
				cp.getCampignNameTF().sendKeys(campaignName+randomName);
				
				String status = eutil.toReadDataFromExcelFile("campaign", 4, 3);
				cp.getCampignStatusTF().sendKeys(status);
				
				String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
				WebElement targetSize = cp.getTargetSizeTF();
				targetSize.clear();
				targetSize.sendKeys(target);
				
				//click on create campaign button 
				cp.getCreateCampaignBtn().click();
				
				//Capture the toaster message
				WebElement toasterMsg = cp.getToasterMsg();
				wutil.waitForVisibilityOfElement(toasterMsg, driver);
				System.out.println(toasterMsg);
				String msg = toasterMsg.getText();
				
				//Verify that campaign is created
				Assert.assertTrue(msg.contains(campaignName));
				
				cp.getCloseToasterMsg().click(); 
				
	}
	
	@Test(groups = "regression")
	public void toCreateCampaignWithExpectedClosingDateTest()  throws IOException,Throwable
	{
		
		JavaUtility jutil=new JavaUtility();
		ExcelUtility eutil=new ExcelUtility();
	
		//click on campaign link using object repository, all the links and buttons on hpme page is saved in Homepage 
		HomePage hp =new HomePage(driver);
		hp.getCampaign().click();
		
		//click on create campaign button
		hp.getCreateCampaignBtn().click();
		
		//Read data from Excel
		//FileInputStream statement is already written above so not repeating again 
		String campName = eutil.toReadDataFromExcelFile("campaign", 1, 2);
		String randomName = jutil.toGetRandomString();
		//Enter name using object repository
		CampaignPage cp=new CampaignPage(driver);
		cp.getCampignNameTF().sendKeys(campName+randomName);
		
		//Target size
		String target = eutil.toReadDataFromExcelFile("campaign", 1, 3);
		cp.getTargetSizeTF().sendKeys(target);
		
		//select the expected closing date 
		WebElement expClosingDate = cp.getExptCloseDateTF();
		String reqDate = jutil.toGetExpectedDate(20);
		wutil.passInput(driver, expClosingDate, reqDate);
		
		//click on create campaign button 
		cp.getCreateCampaignBtn().click();
		
		//capture the toaster msg 
		WebElement toasterMsg = cp.getToasterMsg();
		wutil.waitForVisibilityOfElement(toasterMsg, driver);
		System.out.println(toasterMsg);
		String msg = toasterMsg.getText();
		
		Assert.assertTrue(msg.contains(campName));
		
		//close the toaster msg
		cp.getCloseToasterMsg().click();
	}

}
