package com.testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class HelperAttributeDependsOn {
	
	@Test()
	public void createAcc()
	{
		Reporter.log("create account",true);
	}
	
	@Test(dependsOnMethods = "createAcc")
	public void editAcc()
	{
		Reporter.log("edit account", true);
	}
	
	@Test(dependsOnMethods = {"createAcc", "editAcc"})
	public void deleteAcc()
	{
		Reporter.log("delete account", true);
	}

}

//dependsOnMethods is used when there is dependency between test cases 
//u cannot edit an acc without creating an acc 
//so for editAcc when u give it depends on createAcc, it means the createAcc test case should pass only then this will be executed 
