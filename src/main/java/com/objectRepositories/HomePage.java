package com.objectRepositories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText = "Campaigns") // for now while learning we mentioned only campaign and products link
	private WebElement campaign;    //but in real time we need to mention all links Dashboard, campaigna,contacts,leads,opportunites, product,quotes, purchase orders, Sales order, invoice,Admin console
	
	@FindBy(linkText = "Products") // refer above comment 
	private WebElement product;
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createCampaignBtn;
	
	@FindBy(xpath= "//span[text()='Add Product']")
	private WebElement addProdbtn;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement userIcon;
	
	@FindBy(xpath = "//div[text()='Logout ']") 	//here only logout we mentions as we are learning but u need to mention Admin as well 
	private WebElement logout; 					//another xpath value for logout "//div[@class='dropdown-item logout']" or "//div[text()='Logout ']"

	public WebElement getCampaign() {
		return campaign;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}
	
	public WebElement getAddProdBtn() {
		return addProdbtn;
	}

	public WebElement getUserIcon() {
		return userIcon;
	}

	public WebElement getLogout() { 		
		return logout;
	}

}
