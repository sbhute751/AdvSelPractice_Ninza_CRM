package com.objectRepositories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="productName")
	private WebElement prodNameTF;
	
	@FindBy(name="productCategory")
	private WebElement prodCategoryTF;
	
	@FindBy(name="quantity")
	private WebElement prodQuantityTF;
	
	@FindBy(name="price")
	private WebElement prodPriceTF;
	
	@FindBy(name="vendorId")
	private WebElement prodVendorIdTF;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement addProductbtn;
	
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
	
	public WebElement getAddProductbtn() {
		return addProductbtn;
	}

	public WebElement getProdNameTF() {
		return prodNameTF;
	}

	public WebElement getProdCategoryTF() {
		return prodCategoryTF;
	}

	public WebElement getProdQuantityTF() {
		return prodQuantityTF;
	}

	public WebElement getProdPriceTF() {
		return prodPriceTF;
	}

	public WebElement getProdVendorIdTF() {
		return prodVendorIdTF;
	}


}
