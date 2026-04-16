package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoLoginPage extends BaseClass {
	
	public PojoLoginPage() {
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//div//div//input[@id='loginUserName']")
	private WebElement login;
	
	@FindBy(xpath = "//div//div//input[@id='loginUserPassword']")
	private WebElement password;
	
	@FindBy(xpath = "//div//div//input[@id='login']")
	private WebElement loginbtn;

	public WebElement getLogin() {
		return login;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	
	
	
	
	
	
	
}
