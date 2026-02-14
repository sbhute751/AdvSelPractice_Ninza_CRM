package com.testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class OnlineShop {
	
	@Test
	public void amazon()
	{
		Reporter.log("amazon", true);
	}
	
	@Test
	public void bigbasket()
	{
		Reporter.log("bigbasket", true);
	}
	
	@Test
	public void baskinrobbins()
	{
		Reporter.log("baskinrobbin", true);
	}
	
	@Test
	public void cricbuzz()
	{
		Reporter.log("cricbuzz", true);
	}

}
