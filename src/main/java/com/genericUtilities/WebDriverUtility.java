package com.genericUtilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void waitForPageToLoad(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void waitForVisibilityOfElement(WebElement element, WebDriver driver)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void validateNavigation(String text, WebDriver driver)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlContains(text));
	}
	
	public void switchToFrame(WebDriver driver, int index)
	{
		driver.switchTo().frame(index);
	}

	public void switchToFrame(WebDriver driver, String idorname)
	{
		driver.switchTo().frame(idorname);
	}
	
	public void switchToFrame(WebDriver driver, WebElement element)
	{
		driver.switchTo().frame(element);
	}
	
	public void switchToAlertAndAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertAndDismiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public String switchToAlertAndText(WebDriver driver)
	{
		String text1=driver.switchTo().alert().getText();
		return text1;
		
	}
	
	public void switchToAlertAndSendkeys(WebDriver driver, String text)
	{
		driver.switchTo().alert().sendKeys(text);
	}
	
	public void select(WebElement element, int index)
	{
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	
	public void select(WebElement element, String value)
	{
		Select sel= new Select(element);
		sel.selectByValue(value);
	}
	
	public void select(String text, WebElement element)
	{
		Select sel= new Select(element);
		sel.selectByVisibleText(text);
	}
	
	public void mouseHoverOnWebElement(WebDriver driver, WebElement element)
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void doubleClick(WebDriver driver, WebElement element)
	{
		Actions act= new Actions(driver);
		act.doubleClick(element).perform();
	}
	
	public void passInput(WebDriver driver, WebElement element, String text)
	{
		Actions act= new Actions(driver);
		act.click(element).sendKeys(text).perform();
	}
	
	public void toSwitchTheWindow(WebDriver driver)
	{
		Set<String> allWinId=driver.getWindowHandles();
		for (String windowId : allWinId) {
			driver.switchTo().window(windowId);
		}
	}
	
	public void toTakeSS(WebDriver driver, String filename) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File perm=new File("./errorshorts/"+filename+".png");
		FileHandler.copy(temp,perm); // call or import from selenium 
	}
	
	public void scrollBy(WebDriver driver, int x, int y)
	{
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy("+x+","+y+")");
	}
}
