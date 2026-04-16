package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoConferenceRequest extends BaseClass {

	public PojoConferenceRequest() {

		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//a//span[@class='oneway'])[1]")
	private WebElement conferenceoneway;

	@FindBy(xpath = "(//span[@class='oneway'])[1]")
	private WebElement onewaygrp2;

	@FindBy(xpath = "/html/body/div[3]/div[3]/div[1]/div[1]/form/fieldset/div[2]/div[1]/div[1]/div[2]/div/div/div[1]/div/div/label[2]/a")
	private WebElement conferenceroundtrip;

	@FindBy(xpath = "(//span[@class='roundtrip'])[2]")
	private WebElement rountripgrp2;

	@FindBy(xpath = "(//a//span[@class='multicity '])[1]")
	private WebElement conferencemulticity;

	@FindBy(xpath = "(//label//a//span[@class='multicity '])[1]")
	private WebElement multicitygrp2;

	@FindAll({

			@FindBy(xpath = "(//div//div//input[@type='text'])[2]"),
			@FindBy(xpath = "(//div//div//input[@class='form-control'])[2]")

	})
	private WebElement origin;

	@FindBy(xpath = "(//div//div//input[@type='text'])[4]")
	private WebElement designation;

	@FindBy(xpath = "(//div//div//p//input[@class='form-control date'])[1]")
	private WebElement depatutrdate;

	@FindBy(xpath = "(//div//div//p//input[@class='form-control date'])[1]")
	private WebElement returndate;

	@FindBy(xpath = "(//input[@class='adult'])[1]")
	private WebElement adult;
	
	@FindBy(xpath="(//input[contains(@id,'noOfChild')])[1]")
	private WebElement child;
	
	@FindBy(xpath="(//input[contains(@id,'noOfChild')])[2]")
	private WebElement child2;

	@FindBy(xpath = "(//input[@class='infant removeAriaRequired'])[1]")
	private WebElement infant;
	
	@FindBy(xpath = "(//input[@class='infant removeAriaRequired'])[2]")
	private WebElement infant2;

	@FindBy(xpath = "(//input[@class='currency-value w-100 form-control'])[1]")
	private WebElement expectedfare;
	
	@FindBy(xpath = "(//input[@class='currency-value w-100 form-control'])[2]")
	private WebElement expectedfare2;

	@FindBy(xpath = "(//input[@value='Proceed'])[1]")
	private WebElement proceed1;

	@FindBys({ @FindBy(xpath = "(//div//div//input[@type='text'])[5]"),
			@FindBy(xpath = "(//input[@placeholder='Enter origin city'])[2]") })
	private WebElement origingrp2;

	@FindBys({ @FindBy(xpath = "(//div//div//input[@type='text'])[6]"),
			@FindBy(xpath = "(//input[@placeholder='Enter destination city'])[2]") })
	private WebElement destinationgrp2;

	@FindBy(xpath = "(//input[@class='adult'])[2]")
	private WebElement adultgrp2;

	@FindBy(xpath = "(//input[@class='infant removeAriaRequired'])[2]")
	private WebElement infantgrp2;

	@FindBy(xpath = "(//input[@class='form-control date'])[2]")
	private WebElement depaturedategrp2;

	@FindBy(xpath = "(//input[contains(@placeholder,'Select departure')])[3]")
	private WebElement depaturedategrp2Trip1;
	
	@FindBy(xpath = "(//input[contains(@placeholder,'Select departure')])[4]")
	private WebElement depaturedategrp2Trip2;

	@FindBy(xpath = "(//input[@class='currency-value w-100 form-control'])[2]")
	private WebElement expectedsparegrp2;

	@FindBy(xpath = "(//input[@value='Proceed'])[2]")
	private WebElement proceed2;

	@FindBy(xpath = "//input[@value='Submit']")
	private WebElement submitbtn;

	@FindBy(xpath = "(//div[@class='searching-flights '])[last()-2]")
	private WebElement flightselect2;
	
	@FindBy(xpath = "(//div[@class='searching-flights '])[2]")
	private WebElement flightselect1;

	@FindBy(xpath = "(//div//div//p//input[@class='form-control date'])[1]")
	private WebElement conferenceroundtripgrp2depaturedate;

	@FindBy(xpath = "(//div//div//p//input[@class='form-control date'])[2]")
	private WebElement conferenceroundtripgrp2returndate;
//70
	@FindBy(xpath = "(//div//table//tr//td//a[@class='selected-icon hidden-xs'])[42]")
	private WebElement addflight2grp1;
//114
	@FindBy(xpath = "(//div//table//tr//td//a[@class='selected-icon hidden-xs'])[70]")
	private WebElement addflight2grp2;

	@FindBy(xpath = "(//div//div//input[@type='text'])[6]")
	private WebElement confernceroundtripTrip2Destination;
	
	
	@FindAll({
		@FindBy(xpath = "//div//div//select[@class='ui-datepicker-year visually-hidden']"),
		@FindBy(xpath = "//div//div//select[@class='ui-datepicker-year']")
	})
    private WebElement datepickingyear;
	
	
	@FindAll({
		@FindBy(xpath = "//div//div//div//select[@class='ui-datepicker-month']"),
		@FindBy(xpath = "//div//div//div//select[@class='ui-datepicker-month visually-hidden']")
	})
	private WebElement datepickingmonth;
	
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the origin')])[1]")
	private WebElement Group1OriginTrip1;
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the origin')])[1]")
	private WebElement Group1OriginTrip2;
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the destination')])[1]")
	private WebElement Group1DestinationTrip1;
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the destination')])[1]")
	private WebElement Group1DestinationTrip2;
		
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the origin')])[2]")
	private WebElement Group2OriginTrip1;
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the origin')])[2]")
	private WebElement Group2OriginTrip2;
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the destination')])[1]")
	private WebElement Group2DestinationTrip1;
	
	@FindBy(xpath="(//input[contains(@aria-label,'Please enter the destination')])[1]")
	private WebElement Group2DestinationTrip2;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public WebElement getExpectedfare2() {
		return expectedfare2;
	}



	public WebElement getInfant2() {
		return infant2;
	}



	public WebElement getGroup1OriginTrip1() {
		return Group1OriginTrip1;
	}



	public WebElement getGroup1OriginTrip2() {
		return Group1OriginTrip2;
	}



	public WebElement getGroup1DestinationTrip1() {
		return Group1DestinationTrip1;
	}



	public WebElement getGroup1DestinationTrip2() {
		return Group1DestinationTrip2;
	}



	public WebElement getGroup2OriginTrip1() {
		return Group2OriginTrip1;
	}



	public WebElement getGroup2OriginTrip2() {
		return Group2OriginTrip2;
	}



	public WebElement getGroup2DestinationTrip1() {
		return Group2DestinationTrip1;
	}



	public WebElement getGroup2DestinationTrip2() {
		return Group2DestinationTrip2;
	}



	public WebElement getChild() {
		return child;
	}
	
	

	public WebElement getChild2() {
		return child2;
	}



	public WebElement getDatepickingyear() {
		return datepickingyear;
	}

	public WebElement getDatepickingmonth() {
		return datepickingmonth;
	}

	public WebElement getConferenceoneway() {
		return conferenceoneway;
	}

	
	
	public WebElement getFlightselect1() {
		return flightselect1;
	}

	public WebElement getConferenceroundtrip() {
		return conferenceroundtrip;
	}

	public WebElement getConferencemulticity() {
		return conferencemulticity;
	}

	public WebElement getOrigin() {
		return origin;
	}

	public WebElement getDesignation() {
		return designation;
	}

	public WebElement getDepatutrdate() {
		return depatutrdate;
	}

	public WebElement getAdult() {
		return adult;
	}

	public WebElement getInfant() {
		return infant;
	}

	public WebElement getExpectedfare() {
		return expectedfare;
	}

	public WebElement getProceed1() {
		return proceed1;
	}

	public WebElement getOrigingrp2() {
		return origingrp2;
	}

	public WebElement getDestinationgrp2() {
		return destinationgrp2;
	}

	public WebElement getAdultgrp2() {
		return adultgrp2;
	}

	public WebElement getInfantgrp2() {
		return infantgrp2;
	}

	public WebElement getDepaturedategrp2() {
		return depaturedategrp2;
	}

	public WebElement getExpectedsparegrp2() {
		return expectedsparegrp2;
	}

	public WebElement getProceed2() {
		return proceed2;
	}

	public WebElement getOnewaygrp2() {
		return onewaygrp2;
	}

	public WebElement getRountripgrp2() {
		return rountripgrp2;
	}

	public WebElement getMulticitygrp2() {
		return multicitygrp2;
	}

	public WebElement getSubmitbtn() {
		return submitbtn;
	}

	public WebElement getFlightselect2() {
		return flightselect2;
	}

	public WebElement getReturndate() {
		return returndate;
	}

	public WebElement getConferenceroundtripgrp2depaturedate() {
		return conferenceroundtripgrp2depaturedate;
	}

	public WebElement getConferenceroundtripgrp2returndate() {
		return conferenceroundtripgrp2returndate;
	}

	public WebElement getAddflight2grp1() {
		return addflight2grp1;
	}

	public WebElement getAddflight2grp2() {
		return addflight2grp2;
	}

	public WebElement getDepaturedategrp1() {
		return depaturedategrp2Trip1;
	}
	
	

	public WebElement getDepaturedategrp2Trip1() {
		return depaturedategrp2Trip1;
	}



	public WebElement getDepaturedategrp2Trip2() {
		return depaturedategrp2Trip2;
	}



	public WebElement getConfernceroundtripTrip2Destination() {
		return confernceroundtripTrip2Destination;
	}

}
