package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocCount {

	@Test(invocationCount = 3) 
	public void login() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.close();
	}
}


//invocation count is used to repeat a test case multiple times , using the same test data 
//if no count given invocation count by default will be 1 meaning the test case will run once 
//if invocation count is given as 0 it will skip that test case 