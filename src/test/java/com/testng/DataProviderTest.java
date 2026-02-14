package com.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
	
	@Test(dataProvider = "loginDetails")
	public void login(String username,String password)
	{
		System.out.println(username+"---"+password);
	}
	
	@DataProvider
	public Object[][] loginDetails()
	{
		Object[][] objarr=new Object[2][2];
		objarr[0][0]="varsha";
		objarr[0][1]="123";
		objarr[1][0]="sneha";
		objarr[1][1]="456";
		return objarr;
	}

}

//data provider is used when u want to run the test case again n again with different data 
//eg : for login - to check with differrent credentials 
//steps
//1. first create object of 2 dimentional array 
//2. give the data for the array values 
//3. return that array obj so the return type of the method will also be object [][]
//4. for the method to test with dff data pass dataprovider next to @test mentioning the method name of the method having data
