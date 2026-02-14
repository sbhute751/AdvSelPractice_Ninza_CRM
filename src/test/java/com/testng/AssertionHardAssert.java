package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionHardAssert {
	
	@Test
	public void demo()
	{
		String expectedTitle ="Facebook – log in or sign ";
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualTitle=driver.getTitle();
		
		Assert.assertEquals(actualTitle, expectedTitle); //used to validate between actual and expected 
		System.out.println("test1");
		System.out.println("test2");
	}

}

//if(msg.contains(campname))
//{
//	System.out.println("campaign created with mandatory fields ");
//}
//else
//{
//	System.out.println("campaign with mandatory fields not created ");
//}
	
//assert is used instead of the above commented code,

