package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoAirlineUser extends BaseClass {
	
	public PojoAirlineUser() {
		PageFactory.initElements(driver, this);	
	}
	
	
	@FindAll({
		
		@FindBy(xpath = "//div//div//div//div//input[@name='requestId']"),
		@FindBy(xpath = "//div[@id='requestId-bodyEl']")
	})
	private WebElement reqidsearch;
	
	
	@FindBy(xpath = "//div//em//button//span[text()='Search']")
	private WebElement searchbtn;
	
	
	@FindBy(xpath = "//div//em//button//span[text()='Reset']")
	private WebElement resetbtn;
	
	@FindBy(xpath = "//table//tr//td//div//img[@data-qtip='Process/View request']")
	private WebElement processbtn;
	
	@FindBy(xpath = "(((//table[@class='x-grid-table x-grid-table-resizer'])[4]//tr)[2]//td)[last()]//div//img[1]")
	private WebElement addflight1;
	
	
	@FindBy(xpath = "(((//table[@class='x-grid-table x-grid-table-resizer'])[5]//tr)[2]//td)[last()]//div//img[1]")
	private WebElement addflightgrp1flight2;
	
	@FindBy(xpath = "(//table[@class='x-grid-table x-grid-table-resizer'])[4]//tr[2]//td[last()]//div//img")
	private WebElement Adhocaddflight1;
	
	
	@FindBy(xpath = "(//table[@class='x-grid-table x-grid-table-resizer'])[4]//tr[2]//td[14]//div//a")
	private WebElement Adhocaddflight1taxclip;
	
	@FindBy(xpath = "(//table[@class='x-grid-table x-grid-table-resizer'])[5]//tr[3]//td[14]//div//a")
	private WebElement Adhocaddflight2taxclip;
	
	@FindBy(xpath = "(//table[@class='x-grid-table x-grid-table-resizer'])[6]//tr[2]//td[14]//div//a")
	private WebElement addflight3taxclip;
	
	@FindBy(xpath = "(//table[@class='x-grid-table x-grid-table-resizer'])[7]//tr[2]//td[14]//div//a")
	private WebElement addflight4taxclip;
	
	
	@FindBy(xpath = "(((//table[@class='x-grid-table x-grid-table-resizer'])[5]//tr)[2]//td)[20]//div//img[1]")
	private WebElement addflight1childreq;
	
	@FindBy(xpath = "(//button//span[@class='x-tab-inner'])[4]")
	private WebElement conferenceroundtripgroup1returnsector;
	
	@FindBy(xpath = "(//div//table[@class='x-grid-table x-grid-table-resizer'])[5]//tr[2]//td[20]//div//img")
	private WebElement addflight11;
	
	@FindBy(xpath = "(((//table[@class='x-grid-table x-grid-table-resizer'])[5]//tr)[3]//td)[last()]//div//img[1]")
	private WebElement addflight2;
	
	@FindBy(xpath = "(//table[@class='x-grid-table x-grid-table-resizer'])[6]//tr[3]//td[last()]//img[1]")
	private WebElement Adhocaddflight2;
	
	@FindBy(xpath = "(((//table[@class='x-grid-table x-grid-table-resizer'])[6]//tr)[2]//td)[last()]//div//img[1]")
	private WebElement addflight21;
	
	@FindBy(xpath = "(((//table[@class='x-grid-table x-grid-table-resizer'])[7]//tr)[2]//td)[last()]//div//img[1]")
	private WebElement  addflight22;
	
	
	@FindBy(xpath = "(//button//span[@class='x-tab-inner'])[6]")
	private WebElement conferenceroundtripgroup2returnsector;
	
	@FindAll({
		@FindBy(xpath = "//div[@id='approve']"),
		@FindBy(xpath = "//div//em//button[@id='approve-btnEl']")	
	})
	private WebElement approvebtn;
	
	@FindBy(xpath = "//div//em//button//span[text()='No']")
	private WebElement upsaleno;
	
	@FindBy(xpath = "(//div//em//button[@class='x-tab-center'])[2]")
	private WebElement flightsector2;
	
	@FindBy(xpath = "(//div//em//button[@class='x-tab-center'])[2]")
	private WebElement Adhocflightsector2;
	
	@FindBy(xpath = "(//div//div[@class='x-grid-row-checker'])[1]")
	private WebElement seriesflightselect1;
	
	@FindBy(xpath = "((//table[@class='x-grid-table x-grid-table-resizer'])[6]//div[@class='x-grid-row-checker'])[1]")
	private WebElement seriesflightselect2;
	
	@FindBy(xpath = "(//div//button[@role='button'])[23]")
	private WebElement seriesflightselectsector2;
	
	@FindBy(xpath = "//span//input[@type='checkbox']")
	private WebElement seriesgroupselectflights1;
	
	@FindBy(xpath = "((//table[@class='x-grid-table x-grid-table-resizer'])[6]//td[20]//div//img)[1]")
	private WebElement adhocflightroundtrip2;
	
	
	@FindBy(xpath = "//ul//li//a[@id='responseMenu']")
	private  WebElement responsebtn;
	
	@FindBy(xpath = "//ul//li//a[text()=' Process group resize request ']")
	private WebElement processresizereqbtn;
	
	@FindBy(xpath = "//li//a[text()=' Process payment request ']")
	private WebElement processpaymentrequest;
	
	@FindBy(xpath = "//ul//li[@class='viewRequestUser']")
	private WebElement viewrequest;
	
	@FindBy(xpath = "(//div//table[@class='x-grid-table x-grid-table-resizer'])[6]//tr[3]//td[20]//div//img")
	private WebElement flight2;
	
	@FindBy(xpath = "(//div//div[@class='x-grid-row-checker'])[10]")
	private WebElement seriesRoundtripflight2;
	
	@FindBy(xpath = "//span[text()='Are you sure you want to remove the selected flight?']")
	private WebElement deselectAlert;
	
	@FindBy(xpath="//div[@id='totalFare-bodyEl']//div")
	private WebElement Adultfare;
	
	@FindBy(xpath="//div[@id='childTotalFare-bodyEl']//div")
	private WebElement childFare;
	
	@FindBy(xpath="//div[@id='infantTotalFare-bodyEl']//div")
	private WebElement infantFare;
	
	@FindBy(xpath="//div[@id='fareEvaluatedId-bodyEl']//div")
	private WebElement totalEvalFare;
	
	@FindBy(xpath = "((//table[@class='x-grid-table x-grid-table-resizer'])[4]//div[@class='x-grid-cell-inner x-unselectable'])[15]")
	private WebElement getAdultFareBox;
	
	@FindBy(xpath = "((//div[contains(@id,'dispFareDetailsComponent')])[1]//input[contains(@name,'displacementFareEdit')])[1]")
	private WebElement Adultbasefare;
	
	@FindBy(xpath ="((//div[contains(@id,'dispFareDetailsComponent')])[1]//input[contains(@name,'displacementFareEdit')])[2]")
	private WebElement ChildBasefare;
	
	@FindBy(xpath ="((//div[contains(@id,'dispFareDetailsComponent')])[1]//input[contains(@name,'displacementFareEdit')])[3]")
	private WebElement InfantBasefare;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public WebElement getChildBasefare() {
		return ChildBasefare;
	}

	public WebElement getInfantBasefare() {
		return InfantBasefare;
	}

	public WebElement getGetAdultFareBox() {
		return getAdultFareBox;
	}

	public WebElement getAdultbasefare() {
		return Adultbasefare;
	}

	public WebElement getAddflight3taxclip() {
		return addflight3taxclip;
	}

	public WebElement getAddflight4taxclip() {
		return addflight4taxclip;
	}

	public WebElement getAdhocaddflight2taxclip() {
		return Adhocaddflight2taxclip;
	}

	public WebElement getAdultfare() {
		return Adultfare;
	}

	public WebElement getChildFare() {
		return childFare;
	}

	public WebElement getInfantFare() {
		return infantFare;
	}

	public WebElement getTotalEvalFare() {
		return totalEvalFare;
	}

	public WebElement getAdhocaddflight1taxclip() {
		return Adhocaddflight1taxclip;
	}

	public WebElement getAddflightgrp1flight2() {
		return addflightgrp1flight2;
	}

	public WebElement getDeselectAlert() {
		return deselectAlert;
	}

	public WebElement getSeriesflightselect2() {
		return seriesflightselect2;
	}

	public WebElement getSeriesRoundtripflight2() {
		return seriesRoundtripflight2;
	}

	public WebElement getFlight2() {
		return flight2;
	}

	public WebElement getReqidsearch() {
		return reqidsearch;
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getResetbtn() {
		return resetbtn;
	}

	public WebElement getProcessbtn() {
		return processbtn;
	}

	public WebElement getAddflight1() {
		return addflight1;
	}
	
	

	public WebElement getAdhocaddflight2() {
		return Adhocaddflight2;
	}

	public WebElement getAdhocflightsector2() {
		return Adhocflightsector2;
	}

	public WebElement getAddflight2() {
		return addflight2;
	}

	public WebElement getApprovebtn() {
		return approvebtn;
	}

	public WebElement getUpsaleno() {
		return upsaleno;
	}

	public WebElement getFlightsector2() {
		return flightsector2;
	}

	public WebElement getSeriesflightselect1() {
		return seriesflightselect1;
	}

	public WebElement getSeriesgroupselectflights1() {
		return seriesgroupselectflights1;
	}

	public WebElement getSeriesflightselectsector2() {
		return seriesflightselectsector2;
	}

	public WebElement getConferenceroundtripgroup1returnsector() {
		return conferenceroundtripgroup1returnsector;
	}

	public WebElement getAddflight11() {
		return addflight11;
	}

	public WebElement getAddflight22() {
		return addflight22;
	}
	
	

	public WebElement getAdhocaddflight1() {
		return Adhocaddflight1;
	}

	public WebElement getAddflight21() {
		return addflight21;
	}

	public WebElement getConferenceroundtripgroup2returnsector() {
		return conferenceroundtripgroup2returnsector;
	}

	public WebElement getAddflight1childreq() {
		return addflight1childreq;
	}

	public WebElement getAdhocflightroundtrip2() {
		return adhocflightroundtrip2;
	}

	public WebElement getResponsebtn() {
		return responsebtn;
	}

	public WebElement getProcessresizereqbtn() {
		return processresizereqbtn;
	}

	public WebElement getProcesspaymentrequest() {
		return processpaymentrequest;
	}

	public WebElement getViewrequest() {
		return viewrequest;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
}


