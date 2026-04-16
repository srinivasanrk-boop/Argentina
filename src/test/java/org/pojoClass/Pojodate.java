package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class Pojodate extends BaseClass {
	
	public Pojodate() {
	
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div//div//div//select[@class='ui-datepicker-year']")
	private WebElement year;
	
	@FindBy(xpath = "//div//div//div//select[@class='ui-datepicker-month']")
	private WebElement month;
	
	@FindBy(xpath = "//table//tr//td//a")
	private WebElement dates;

	public WebElement getYear() {
		return year;
	}

	public WebElement getMonth() {
		return month;
	}

	public WebElement getDates() {
		return dates;
	}
	
	
	
	
	
	
	

}
