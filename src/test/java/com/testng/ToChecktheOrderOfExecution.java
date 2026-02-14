package com.testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToChecktheOrderOfExecution {
	
	@Test
	public void a11()
	{
		Reporter.log("a11", true);
	}
	
	@Test
	public void a10()
	{
		Reporter.log("a10", true);
	}
	
	@Test
	public void a9()
	{
		Reporter.log("a9", true);
	}
	
	@Test
	
	public void a14()
	{
		Reporter.log("a14", true);
	}
	
	@Test
	public void a5()
	{
		Reporter.log("a5", true);
	}

}
