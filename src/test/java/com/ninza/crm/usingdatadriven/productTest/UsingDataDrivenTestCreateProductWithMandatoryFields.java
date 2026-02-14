package com.ninza.crm.usingdatadriven.productTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;

import org.apache.poi.ss.usermodel.Sheet;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingDataDrivenTestCreateProductWithMandatoryFields {
	
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		//4. Create Product with Mandatory Field
		//Login to Ninza CRM --> 
		//Click on Products Link -->
		//Click on Add Product -->
		//Enter Product Name, Select Product Category, Enter Quantity and Price, and Select Vendor -->
		//Click on Add button -->
		//Capture the success message -->
		//Verify that product is added -->
		//Logout of the application
		
		//to avoid the chrome broswer change password pop up
		ChromeOptions settings = new ChromeOptions();
		Map<String,Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		//Read data from commonData
		FileInputStream fis1=new FileInputStream("./src/main/resources/CommonDataNinzaCRM.Properties");
		Properties pobj=new Properties();
		pobj.load(fis1);
				
		String browser = pobj.getProperty("browser");
		String url = pobj.getProperty("url");
		String username = pobj.getProperty("username");
		String password = pobj.getProperty("password");
				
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
		//go to the application url
		driver.get(url);
					
						
		//login to Ninza Crm
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[\"type='submit'\"]")).click();
							
		
		//click on product link 
		driver.findElement(By.linkText("Products")).click();
		
		//click on Add Product button to create a new product 
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		
		//check if the user is navigated to create new product page 
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.urlContains("products"));
		
		//Enter Product Name, Select Product Category, Enter Quantity and Price, and Select Vendor -->
		//product name
		//generate random product name
		String randomName=UUID.randomUUID().toString().replace("-", "").substring(0, 5);
		FileInputStream fis2=new FileInputStream("./src/test/resources/NinzaExcelData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet("product");
		String prodName = sh.getRow(1).getCell(2).getStringCellValue();
		driver.findElement(By.name("productName")).sendKeys(prodName+randomName);
		
		//select product category
		String product_category = sh.getRow(1).getCell(5).getStringCellValue();
		WebElement prod_category = driver.findElement(By.name("productCategory"));
		Select sel1=new Select(prod_category);
		sel1.selectByValue(product_category);
		
		//Enter quantity
		String quant = sh.getRow(1).getCell(3).getStringCellValue();                                        //error
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(quant);
		
		//Enter Price
		String price_per_unit = sh.getRow(1).getCell(4).getStringCellValue();
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(price_per_unit);
		
		
		//select vendor
		String venDor = sh.getRow(1).getCell(6).getStringCellValue();
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select sel2=new Select(vendor);
		sel2.selectByValue(venDor);
		
		//Click on Add button
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		//capture the successmsg 
		WebElement successmsg = driver.findElement(By.className("Toastify__toast-body"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
		String msg = successmsg.getText();
		System.out.println(successmsg);
		if(msg.contains(prodName))
		{
			System.out.println("Product created successfully");
		}
		else
		{
			System.out.println("Product creation failed");
		}
		
		//logout from the application 
		WebElement user_icon = driver.findElement(By.className("user-icon"));
		Actions action =new Actions(driver);
		action.moveToElement(user_icon).click().perform();
		WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
		action.moveToElement(logout).click().perform();
	}

}
