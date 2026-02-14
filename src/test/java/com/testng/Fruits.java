package com.testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Fruits {
	
	@Test
	public void Apple() //ascii value will be checked and in that order it will executed 
	{
		Reporter.log("Apple", true);
	}
	
	@Test
	public void mango()
	{
		Reporter.log("mango", true);
	}
	
	@Test
	public void Banana()
	{
		Reporter.log("Banana", true);
	}
	
	@Test
	public void kiwi()
	{
		Reporter.log("kiwi", true);
	}
}
