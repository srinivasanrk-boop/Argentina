package org.pojoClass;

import org.apache.hc.client5.http.impl.cookie.BasicSecureHandler;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoRequest extends BaseClass {

	public PojoRequest() {
		PageFactory.initElements(driver, this);
	}

	@FindAll({ @FindBy(xpath = "//div//div//ul//li//a[@id='newbookingMenu']"),
	@FindBy(xpath = "//*[@id=\"newbookingMenu\"]") })
	private WebElement newbooking;

	@FindBy(xpath = "//div//div//li[@class='adhocRequest']")
	private WebElement adhoc;

	@FindBy(xpath = "//div//div//li[@class='seriesRequest']")
	private WebElement series;

	@FindBy(xpath = "//div//div//li[@class='conferenceRequest']")
	private WebElement conference;

	@FindBy(xpath = "//div//div//li[@class='adhocInstantQuoteRequest']")
	private WebElement instantquote;

	@FindBy(xpath = "//a//span[@class='oneway ']")
	private WebElement oneway;

	@FindAll({

			@FindBy(xpath = "//div//div//div//label[@class='roundtrip  active ']"),
			@FindBy(xpath = "//div//div//div//label[@id='ext-gen1069']")

	})
	private WebElement roundtrip;

	@FindAll({ @FindBy(xpath = "//div//div//div//label[@class='border-none multicity ']") })
	private WebElement multiciti;

	@FindAll({

			@FindBy(xpath = "(//div//div//input[@class='form-control'])[2]"),
			@FindBy(xpath = "//div//div//input[@id='sourceVal0']")

	})
	private WebElement origin;

	@FindAll({

			@FindBy(xpath = "//div//div//div//div//div//input[@id='requestGroupName']"),
			@FindBy(xpath = "(//div//div//div//div//div//input[@class='form-control'])[1]") })
	private WebElement grouppname;
	
	
	@FindBy(xpath = "(//a[@class='accord-modify '])[1]")
	private WebElement viewandedit;
	

	@FindBy(xpath = "//input[@value='Select date']")
	private WebElement selectdate;


	public WebElement getViewandedit() {
		return viewandedit;
	}

	public WebElement getSelectdate() {
		return selectdate;
	}

	@FindAll({

			@FindBy(xpath = "//div//div//input[@id='destinationVal0']"),
			@FindBy(xpath = "(//div//div//input[@class='form-control'])[3]") })
	private WebElement designation;

	@FindAll({ @FindBy(xpath = "//input[@placeholder=\"Select departure date\"]"),
			@FindBy(xpath = "//div//div//input[@id='travelDateDisplay0']") })
	private WebElement depaturedate;

	@FindBy(xpath = "//div//div//input[@id='travelDateDisplay1']")
	private WebElement depaturedatetrip2;

	@FindBy(xpath = "//div//div//input[@id='travelDateDisplay1']")
	private WebElement returndate;

	@FindBy(xpath = "//div//div//div//input[@id='noOfAdult']")
	private WebElement noofadults;
	
	@FindBy(xpath = "//div//div//div//input[@id='noOfChild']")
	private WebElement noofchilds;

   @FindBy(xpath = "//div//div//div//input[@id='noOfInfant']") 
	private WebElement noOfInfant;

	@FindAll({

			@FindBy(xpath = "//div//div//input[@id='passengerFareWithCommaSeparator']"),
			@FindBy(xpath = "//div//div//input[@class='currency-value w-100']") })
	private WebElement expectedspares;

	@FindAll({

			@FindBy(xpath = "//div//div//div//select[@id='groupCategoryValue']"),
			@FindBy(xpath = "//div//div//div//select[@class='form-control border-none']") })
	private WebElement groupcategory;

	@FindBy(xpath = "//div//div//textarea[@id='remarks']")
	private WebElement remarks;

	@FindBy(xpath = "//input[@name='submit button']")
	private WebElement submit;



	@FindBy(xpath = "(//*[@class='table searching-flights '])[1]")		
	private WebElement flightselect;

	@FindBy(xpath = "//div//p[@id='setInfoMessage']")
	private WebElement requestId;

	@FindAll({ @FindBy(xpath = "//div//div//input[@id='sourceVal1']"),
			@FindBy(xpath = "(//div//div//input[@class='form-control'])[4]") })
	private WebElement trip2origin;

	@FindBy(xpath = "//div//div//input[@id='destinationVal1']")
	private WebElement trip2destination;

	@FindBy(xpath = "//input[@type='button']")
	private WebElement getquotebtn;

	@FindBy(xpath = "(//input[@type='button'])[2]")
	private WebElement instantsubmitbtn;

	@FindBy(xpath = "//input[@id='agreeTermsAndConditions']")
	private WebElement termsandconditionbtn;

	@FindBy(xpath = "(//div[@class='searching-flights-panel '])[last()-5]")
	private WebElement flightselect2;

	@FindBy(xpath = "(//div//table//tr//td//a[@class='selected-icon hidden-xs'])[35]")
	private WebElement flighttrip2fl1;
	
	
	

	
	
	
	
	public WebElement getNoofchilds() {
		return noofchilds;
	}

	public WebElement getNewbooking() {
		return newbooking;
	}

	public WebElement getAdhoc() {
		return adhoc;
	}

	public WebElement getSeries() {
		return series;
	}

	public WebElement getConference() {
		return conference;
	}

	public WebElement getInstantquote() {
		return instantquote;
	}

	public WebElement getOneway() {
		return oneway;
	}

	public WebElement getRoundtrip() {
		return roundtrip;
	}

	public WebElement getMulticiti() {
		return multiciti;
	}

	public WebElement getOrigin() {
		return origin;
	}

	public WebElement getDesignation() {
		return designation;
	}

	public WebElement getDepaturedate() {
		return depaturedate;
	}

	public WebElement getReturndate() {
		return returndate;
	}

	public WebElement getNoOfInfant() {
		return noOfInfant;
	}

	public WebElement getExpectedspares() {
		return expectedspares;
	}

	public WebElement getGroupcategory() {
		return groupcategory;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getGrouppname() {
		return grouppname;
	}

	public WebElement getNoofadults() {
		return noofadults;
	}

	public WebElement getRemarks() {
		return remarks;
	}

	public WebElement getFlightselect() {
		return flightselect;
	}

	public WebElement getRequestId() {
		return requestId;
	}

	public WebElement getTrip2origin() {
		return trip2origin;
	}

	public WebElement getTrip2destination() {
		return trip2destination;
	}

	public WebElement getDepaturedatetrip2() {
		return depaturedatetrip2;
	}

	public WebElement getGetquotebtn() {
		return getquotebtn;
	}

	public WebElement getInstantsubmitbtn() {
		return instantsubmitbtn;
	}

	public WebElement getTermsandconditionbtn() {
		return termsandconditionbtn;
	}

	public WebElement getFlightselect2() {
		return flightselect2;
	}

	public WebElement getFlighttrip2fl1() {
		return flighttrip2fl1;
	}

}