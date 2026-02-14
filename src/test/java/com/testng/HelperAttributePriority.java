package com.testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class HelperAttributePriority {
	
	@Test(priority = -1) //priority is given to set the order of execution , least number executes first so here the order is -2,-1,2
	public void add()
	{
		Reporter.log("add",true);
	}
	
	@Test(priority =-2 ) //if there is no priority set , by default the priority is 0 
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
