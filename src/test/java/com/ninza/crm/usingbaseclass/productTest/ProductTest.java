package com.ninza.crm.usingbaseclass.productTest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.baseTest.BaseClass;
import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;
import com.objectRepositories.HomePage;
import com.objectRepositories.LoginPage;
import com.objectRepositories.ProductPage;

public class ProductTest extends BaseClass{
	
	@Test(groups = {"smoke","regression"}) //mention groups of both smoke and regression when u can to run that test case in both smoke and regression 
	public void toCreateProductWithMandatoryFieldsTest() throws IOException, Throwable
	{
	
				ExcelUtility eutil=new ExcelUtility();
				JavaUtility jutil= new JavaUtility();
				
				//click on product link 
				HomePage hp=new HomePage(driver);
				hp.getProduct().click();
				
				//create product web elements are stored in product page 
				ProductPage pp=new ProductPage(driver); // create object of the product page 
				
				//click on Add Product button to create a new product 
				hp.getAddProdBtn().click();
				
				//read the data from excel in excel utility call if with ref variable
				String prodName = eutil.toReadDataFromExcelFile("product", 1, 2);
				String randomName = jutil.toGetRandomString(); //call randomString method to generate 
				pp.getProdNameTF().sendKeys(prodName+randomName);
				
				//select product category
				//String product_category = sh.getRow(1).getCell(5).getStringCellValue();
				String product_category=eutil.toReadDataFromExcelFile("product", 1, 5);
				WebElement prod_category = pp.getProdCategoryTF();
				Select sel1=new Select(prod_category);
				sel1.selectByValue(product_category);
				
				//Enter quantity                                       
				String quant=eutil.toReadDataFromExcelFile("product", 1, 3);
				WebElement quantity = pp.getProdQuantityTF();
				quantity.clear();
				quantity.sendKeys(quant);
				
				//Enter Price
				//String price_per_unit = sh.getRow(1).getCell(4).getStringCellValue();
				String price_per_unit =eutil.toReadDataFromExcelFile("product", 1, 4);
				WebElement price = pp.getProdPriceTF();
				price.clear();
				price.sendKeys(price_per_unit);
				
				
				//select vendor
				//String venDor = sh.getRow(1).getCell(6).getStringCellValue();
				String venDor = eutil.toReadDataFromExcelFile("product", 1, 6);
				WebElement vendor = pp.getProdVendorIdTF();
				Select sel2=new Select(vendor);
				sel2.selectByValue(venDor);
				
				//Click on Add button
				pp.getAddProductbtn().click();
				
				//capture the toaster msg 
				WebElement toasterMsg = pp.getToasterMsg();
				wutil.waitForVisibilityOfElement(toasterMsg, driver);
				String msg = toasterMsg.getText();
				System.out.println(toasterMsg);
				
				//verify if the product is created 
				Assert.assertTrue(msg.contains(prodName));
				
				//close the toaster msg 
				pp.getCloseToasterMsg().click();
			
			}
	}
