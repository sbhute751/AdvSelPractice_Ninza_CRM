package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HelperAttributeEnabled {
	
	@Test(enabled=false) //enabled false skips the test case. note mentioned at the end of the test case 
	public void add()
	{
		Reporter.log("add",true);
	}
	
	@Test(priority =-2 )
	public void sub()
	{
		Reporter.log("sub", true);
	}
	
	@Test(priority = 2)
	public void mul()
	{
		Reporter.log("mul", true);
	}
}

//Note:
//enabled : false skips that test case 
//enabled : true, that test case will be executed 
//if no value is given in enabled, it will consider default value as true and execute that test case i.e do not write enabled near @test
