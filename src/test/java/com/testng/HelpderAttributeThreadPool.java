package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HelpderAttributeThreadPool {
	
	@Test(invocationCount =4,threadPoolSize =2)
	public void Login() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.close();
	}

}

//threadpoolsize is used to execute the test cases repeatedly with the same data but simultaniously 
//inv count =4 and threadpoolsize =2 
//means -> 4 executions will be divided 2 times 
//i.e 2 browsers will open simultaniously -> close and then the next 2 browsers will open simultaniously 