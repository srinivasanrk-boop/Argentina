package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoFareSetup extends BaseClass {

	public PojoFareSetup() {
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath = "//ul//li//a[@id='faresetupMenu']")
	private WebElement faresetup;
	
	@FindBy(xpath = "//ul//li//a[text()=' Fare type settings ']")
	private WebElement faretypesetting;
	
	@FindBy(xpath = "//ul//li//ul//li//a[text()=' Create fare type matrix ']")
	private WebElement createfaretypematrix;
	
	@FindBy(xpath = "//ul//li//ul//li//a[text()=' View fare type matrix ']")
	private WebElement viewfaretypematrix;
	
	@FindBy(xpath = "//ul//li//ul//li//a[text()=' Map Fare type matrix ']")
	private WebElement mapfaretypematrix;
	
	@FindBy(xpath = "//li//a[text()=' Discount fare ']")
	private WebElement discountfare;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' Create discount matrix ']")
	private WebElement creatediscountmatrix;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' View discount matrix ']")
	private WebElement viewdiscountmatrix;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' Map discount matrix ']")
	private WebElement mapdiscountmatrix;
	
	@FindBy(xpath = "//li//a[text()=' Static fare ']")
	private WebElement staticfare;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' Create fare matrix ']")
	private WebElement createfarematrix;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' View fare matrix ']")
	private WebElement viewfarematrix;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' Map fare matrix ']")
	private WebElement mapfarematrix;
	
	@FindBy(xpath = "//li//a[text()=' Surcharge settings ']")
	private WebElement surchargesetting;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' Create surcharge ']")
	private WebElement createsurcharge;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' View surcharge ']")
	private WebElement viewsurchaege;
	
	@FindBy(xpath = "//li//ul//li//a[text()=' Map surcharge ']")
	private WebElement mapsurcharge;
	
	@FindBy(xpath = "//input[@name='newDiscountProfileName']")
	private WebElement profilenametextbox;
	
	@FindBy(xpath = "(//div//div//div[@role='button'])[2]")
	private WebElement loadfactortypedropdown;
	
	@FindBy(xpath = "//div//em//button//span[text()='Next']")
	private WebElement nextbutton;
	
	@FindBy(xpath = "//div//input[@name='dicountBookingCapacity']")
	private WebElement bookedloadfactorbox;
	
	@FindBy(xpath = "//div//div//a[text()='Add ']")
	private WebElement addbutton;
	
	@FindBy(xpath = "(//div//div//a[text()='Add '])[2]")
	private WebElement addbutton2;
	
	@FindBy(xpath = "(//div//em//button//span[text()='Next'])[2]")
	private WebElement nextbutton2;
	
	@FindBy(xpath = "(//div[@role='button'])[7]")
	private WebElement daystodepatureincrease;
	
	@FindBy(xpath = "(//div[@role='button'])[8]")
	private WebElement daystodepaturedecrease;
	
	@FindBy(xpath = "//span[text()='Generate']")
	private WebElement generatebtn;
	
	@FindBy(xpath = "//em//button//span[text()='Update']")
	private WebElement updatebtn;
	
	@FindBy(xpath ="//em//button//span[text()='Submit']")
	private WebElement submitbtn;
	
	@FindBy(xpath = "(//div//div//input[@role='textbox'])[7]")
	private WebElement fare1;
	
	@FindBy(xpath = "(//div//div//input[@role='textbox'])[8]")
	private WebElement fare2;

	@FindBy(xpath = "(//div//div//input[@role='textbox'])[9]")
	private WebElement fare3;
	
	@FindBy(xpath = "(//div//div//div[@role='button'])[1]")
	private WebElement discountprofiletype;
	
	@FindBy(xpath = "(//div//em//button//span[text()='Next'])[2]")
	private WebElement discountnextbtn;
	
	@FindBy(xpath = "//input[@name='policyName_DISCOUNT']")
	private WebElement discountpolicyname;
	
	@FindBy(xpath = "//input[@name='startDate_DISCOUNT']")
	private WebElement discountstartdate;
	
	@FindBy(xpath = "//input[@name='endDate_DISCOUNT']")
	private WebElement discountenddate;
	
	@FindBy(xpath = "(//input[@class='x-form-field x-form-text x-form-empty-field'])[6]")
	private WebElement discountmatrixbox;
	
	@FindBy(xpath = "//input[@name='policyName_SURCHARGE']")
	private WebElement surchargepolicyname;
	
	@FindBy(xpath = "(//input[@class='x-form-field x-form-text x-form-empty-field'])[6]")
	private WebElement surchargematrixbox;
	
	@FindBy(xpath = "//input[@name='startDate_SURCHARGE']")
	private WebElement surchargestartdate;
	
	@FindBy(xpath = "//input[@name='endDate_SURCHARGE']")
	private WebElement surchargeenddate;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public WebElement getFaresetup() {
		return faresetup;
	}

	public WebElement getFaretypesetting() {
		return faretypesetting;
	}

	public WebElement getCreatefaretypematrix() {
		return createfaretypematrix;
	}

	public WebElement getViewfaretypematrix() {
		return viewfaretypematrix;
	}

	public WebElement getMapfaretypematrix() {
		return mapfaretypematrix;
	}

	public WebElement getDiscountfare() {
		return discountfare;
	}

	public WebElement getCreatediscountmatrix() {
		return creatediscountmatrix;
	}

	public WebElement getViewdiscountmatrix() {
		return viewdiscountmatrix;
	}

	public WebElement getMapdiscountmatrix() {
		return mapdiscountmatrix;
	}

	public WebElement getStaticfare() {
		return staticfare;
	}

	public WebElement getCreatefarematrix() {
		return createfarematrix;
	}

	public WebElement getViewfarematrix() {
		return viewfarematrix;
	}

	public WebElement getMapfarematrix() {
		return mapfarematrix;
	}

	public WebElement getSurchargesetting() {
		return surchargesetting;
	}

	public WebElement getCreatesurcharge() {
		return createsurcharge;
	}

	public WebElement getViewsurchaege() {
		return viewsurchaege;
	}

	public WebElement getMapsurcharge() {
		return mapsurcharge;
	}

	public WebElement getProfilenametextbox() {
		return profilenametextbox;
	}

	public WebElement getLoadfactortypedropdown() {
		return loadfactortypedropdown;
	}

	public WebElement getNextbutton() {
		return nextbutton;
	}

	public WebElement getBookedloadfactorbox() {
		return bookedloadfactorbox;
	}

	public WebElement getAddbutton() {
		return addbutton;
	}
	
	public WebElement getAddbutton2() {
		return addbutton2;
	}

	public WebElement getNextbutton2() {
		return nextbutton2;
	}

	public WebElement getDaystodepatureincrease() {
		return daystodepatureincrease;
	}

	public WebElement getDaystodepaturedecrease() {
		return daystodepaturedecrease;
	}

	public WebElement getGeneratebtn() {
		return generatebtn;
	}

	public WebElement getUpdatebtn() {
		return updatebtn;
	}

	public WebElement getSubmitbtn() {
		return submitbtn;
	}

	public WebElement getFare1() {
		return fare1;
	}

	public WebElement getFare2() {
		return fare2;
	}

	public WebElement getFare3() {
		return fare3;
	}

	public WebElement getDiscountprofiletype() {
		return discountprofiletype;
	}

	public WebElement getDiscountnextbtn() {
		return discountnextbtn;
	}

	public WebElement getDiscountpolicyname() {
		return discountpolicyname;
	}

	public WebElement getDiscountstartdate() {
		return discountstartdate;
	}

	public WebElement getDiscountenddate() {
		return discountenddate;
	}

	public WebElement getDiscountmatrixbox() {
		return discountmatrixbox;
	}

	public WebElement getSurchargepolicyname() {
		return surchargepolicyname;
	}

	public WebElement getSurchargematrixbox() {
		return surchargematrixbox;
	}

	public WebElement getSurchargestartdate() {
		return surchargestartdate;
	}

	public WebElement getSurchargeenddate() {
		return surchargeenddate;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
