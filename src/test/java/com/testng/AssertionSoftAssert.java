package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionSoftAssert {
	
	@Test
	public void demo()
	{
		String expectedTitle="Facebook – log in or sign ";
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualTitle=driver.getTitle();
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(actualTitle, expectedTitle);
		System.out.println("Test1");
		System.out.println("Test2");
		sa.assertAll();
	}

}
