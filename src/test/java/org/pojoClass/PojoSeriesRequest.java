package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoSeriesRequest extends BaseClass {
	
	public PojoSeriesRequest() {
		PageFactory.initElements(driver,this);
	}
	
	
	
	
	@FindBy(xpath = "//div//label[@for='tripType_oneWay']")
	private WebElement seriesoneway;
	
	@FindBy(xpath = "//div//label[@for='tripType_roundTrip']")
	private WebElement seriesroundtrip;
	
	
	@FindBy(xpath = "//div//label[@for='tripType_multiCity']")
	private WebElement seriesmulticity;
	
	@FindBy(xpath = "(//input[@type='button'])[1]")
	private WebElement seriesdate;
	
	@FindBy(xpath = "(//input[@type='text'])[9]")
	private WebElement seriesstartdate;
	
	
	@FindBy(xpath = "(//input[@type='text'])[10]")
	private WebElement seriesenddate;
	
	@FindBy(xpath = "((//input[@type='button']))[2]")
	private WebElement seriesproceed;
	
	@FindBy(xpath = "((//input[@type='button']))[3]")
	private WebElement dateseriesproceed;
	
	@FindBy(xpath = "(//div//div//div//input[@class='adult'])[1]")
	private WebElement noofadult;
	
	@FindBy(xpath = "(//input[@placeholder='Infant'])[1]")
	private WebElement noofinfant;
	
	@FindBy(xpath = "(//input[@placeholder='Child'])[1]")
	private WebElement noOfChild;
	
	@FindBy(xpath = "(//input[@placeholder='Expected fare / pax'])[1]")
	private WebElement expectedfare;
	
	
	@FindBy(xpath = "((//input[@type='button']))[4]")
	private WebElement createlist;
	
	@FindBy(xpath = "(//input[@type='button'])[5]")
	private WebElement submit;
	
	@FindBy(xpath = "(//input[@placeholder='Select start date'])[1]")
	private WebElement dateroundtripstartdate;
	
	@FindBy(xpath = "(//input[@placeholder='Select end date'])[1]")
	private WebElement dateroundtripenddate;
	
	
	@FindBy(xpath = "(//div//div[@class='searching-flights-panel '])[1]")
	private WebElement selectflight1;
	
	@FindBy(xpath = "(//div[@class='searching-flights-panel '])[36]")
	private WebElement selectflight2;
	
	
	
	
	
	
	
	
	

	public WebElement getNoOfChild() {
		return noOfChild;
	}

	public WebElement getSeriesoneway() {
		return seriesoneway;
	}

	public WebElement getSeriesroundtrip() {
		return seriesroundtrip;
	}

	public WebElement getSeriesmulticity() {
		return seriesmulticity;
	}

	public WebElement getSeriesdate() {
		return seriesdate;
	}

	public WebElement getSeriesstartdate() {
		return seriesstartdate;
	}

	public WebElement getSeriesenddate() {
		return seriesenddate;
	}

	public WebElement getSeriesproceed() {
		return seriesproceed;
	}

	public WebElement getDateseriesproceed() {
		return dateseriesproceed;
	}

	public WebElement getNoofadult() {
		return noofadult;
	}

	public WebElement getNoofinfant() {
		return noofinfant;
	}

	public WebElement getExpectedfare() {
		return expectedfare;
	}

	public WebElement getCreatelist() {
		return createlist;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getDateroundtripstartdate() {
		return dateroundtripstartdate;
	}

	public WebElement getDateroundtripenddate() {
		return dateroundtripenddate;
	}

	public WebElement getSelectflight1() {
		return selectflight1;
	}

	public WebElement getSelectflight2() {
		return selectflight2;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
