package com.objectRepositories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	
	public CampaignPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="campaignName")
	private WebElement campignNameTF;
	
	@FindBy(name="campaignStatus")
	private WebElement campignStatusTF;
	
	@FindBy(name="targetSize")
	private WebElement targetSizeTF;
	
	@FindBy(name="expectedCloseDate")
	private WebElement exptCloseDateTF;
	
	@FindBy(name="targetAudience")
	private WebElement targetAudienceTF;
	
	@FindBy(name="description")
	private WebElement descriptionTF;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement createCampaignBtn;
	
	@FindBy(xpath="//div[@class='Toastify__toast-body']")   // another way to locate the toaster msg //div[@role='alert']
	private WebElement toasterMsg;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closeToasterMsg;

	public WebElement getToasterMsg() {
		return toasterMsg;
	}

	public WebElement getCloseToasterMsg() {
		return closeToasterMsg;
	}

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}

	public WebElement getCampignNameTF() {
		return campignNameTF;
	}

	public WebElement getCampignStatusTF() {
		return campignStatusTF;
	}

	public WebElement getTargetSizeTF() {
		return targetSizeTF;
	}

	public WebElement getExptCloseDateTF() {
		return exptCloseDateTF;
	}

	public WebElement getTargetAudienceTF() {
		return targetAudienceTF;
	}

	public WebElement getDescriptionTF() {
		return descriptionTF;
	}
}
