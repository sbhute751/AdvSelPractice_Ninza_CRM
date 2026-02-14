package com.ninza.crm.usingobjrepository.productTest;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.genericUtilities.ExcelUtility;
import com.genericUtilities.JavaUtility;
import com.genericUtilities.PropertiesFileUtility;
import com.genericUtilities.WebDriverUtility;
import com.objectRepositories.HomePage;
import com.objectRepositories.LoginPage;
import com.objectRepositories.ProductPage;

public class CreateProductWithMandatoryFields {
	
	public static void main(String[] args) throws Throwable {
		
		//to avoid the chrome broswer change password pop up
		ChromeOptions settings = new ChromeOptions();
		Map<String,Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		//create object of all the utility files
		ExcelUtility eutil=new ExcelUtility();
		JavaUtility jutil= new JavaUtility();
		PropertiesFileUtility putil= new PropertiesFileUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		//read the data of properties file using utility		
		String browser = putil.toReadDataFromPropertiesFile("browser");
		String url = putil.toReadDataFromPropertiesFile("url");
		String username = putil.toReadDataFromPropertiesFile("username");
		String password = putil.toReadDataFromPropertiesFile("password");
				
		WebDriver driver;
		if(browser.equals("Chrome"))
		{
			driver=new ChromeDriver(settings);
		}
		else if(browser.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browser.equals("Edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver(settings);
		}
				
		driver.manage().window().maximize();
		wutil.waitForPageToLoad(driver);
				
		//go to the application url
		driver.get(url);
					
						
		//login to Ninza Crm using object repository 
		LoginPage lp=new LoginPage(driver);
		lp.getUsernameTF().sendKeys(username);
		lp.getPasswordTF().sendKeys(password);
		lp.getSignInButton().click();
							
		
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
		if(msg.contains(prodName))
		{
			System.out.println("Product created successfully");
		}
		else
		{
			System.out.println("Product creation failed");
		}
		
		//close the toaster msg 
		pp.getCloseToasterMsg().click();
		
		//logout from the application 
		WebElement user_icon = hp.getUserIcon();
		wutil.mouseHoverOnWebElement(driver, user_icon);
		WebElement logout = hp.getLogout();
		wutil.mouseHoverOnWebElement(driver, logout);
	}

}
