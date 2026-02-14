package com.objectRepositories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
		WebDriver driver;
		public LoginPage (WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements(driver, this); // select the last option on cntrl+space
		}
		
		
		//@FindBy(id="username")      // this is used to located webelement by 1 locator if that fails it will stuck
		//private WebElement usernameTF;
		
		//instead we will use @FindAll which accepts more then 1 locator startegy for 1 webelement so even if 1 fails with the use of other locator it will work 
		@FindAll({@FindBy(id="username"),@FindBy(name="username")})// it acts like or operator,either locate using id or name
		private WebElement usernameTF;
		
		//diff between @FindAll and @FindBys -> @FindAll acts like OR operator and @FindBys acts like AND operator 
		//@FindBys is not recommended 
		
		@FindAll({@FindBy(id="inputPassword"),@FindBy(name="password")})
		private WebElement passwordTF;
		
		@FindBy(xpath="//button[text()='Sign In']")
		private WebElement signInButton;

		public WebElement getUsernameTF() {
			return usernameTF;
		}

		public WebElement getPasswordTF() {
			return passwordTF;
		}

		public WebElement getSignInButton() {
			return signInButton;
		}

	}
