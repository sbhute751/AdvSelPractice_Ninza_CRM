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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryFields {

	public static void main(String[] args) {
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
		
		//launching empty browser 
		WebDriver driver= new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//go to the application url 
		driver.get("http://49.249.28.218:8098/");
		
		//login to NInza Crm
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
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
		driver.findElement(By.name("productName")).sendKeys("Keyba");
		//select product category
		WebElement prod_category = driver.findElement(By.name("productCategory"));
		Select sel1=new Select(prod_category);
		sel1.selectByValue("Electronics");
		//Enter quantity
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys("10");
		//Enter Price
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("20");
		//select vendor
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select sel2=new Select(vendor);
		sel2.selectByIndex(14);
		
		//Click on Add button
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		//capture the successmsg 
		WebElement successmsg = driver.findElement(By.className("Toastify__toast-body"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successmsg));
		String msg = successmsg.getText();
		System.out.println(successmsg);
		if(msg.contains("Keyba"))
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
