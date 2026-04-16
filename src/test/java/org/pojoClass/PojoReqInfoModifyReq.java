package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoReqInfoModifyReq extends BaseClass{
	
	
	public PojoReqInfoModifyReq() {
		
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(id = "requestinfoMenu")
	private WebElement requestinfo;
	
	@FindBy(xpath = "//ul/li//a[text()=' View request ']")
	private WebElement viewrequest;
	
	@FindBy(xpath = "//ul/li//a[text()=' Make payment ']")
	private WebElement makepayment;
	
	
	
	@FindBy(xpath = "//ul//li//a[contains(text(),' Add passenger ')]")
	private WebElement addpassenger;
	
	@FindBy(xpath = "//ul/li//a[text()=' Add ancillaries ']")
	private WebElement addancillary;
	
	@FindBy(xpath = "//ul/li//a[text()=' View bookings ']")
	private WebElement viewbooking;
	
	@FindBy(id = "modifyrequestMenu")
	private WebElement modifyrequest;
	
	@FindBy(xpath = "//ul//li//a[text()=' Downsize ']")
	private WebElement downsize;
	
	@FindBy(xpath = "//ul//li//a[text()=' Upsize ']")
	private WebElement upsize;
	
	@FindBy(xpath = "//ul//li//a[text()=' Divide ']")
	private WebElement divide;
	
	@FindBy(xpath = "//ul//li//a[text()=' Change itinerary ']")
	private WebElement changeitenery;
	
	@FindBy(xpath = "//div//input[@id='requestMasterId']")
	private WebElement reqIdsearch;
	
	@FindBy(xpath = "//select[@id='status']")
	private WebElement status;
	
	@FindBy(xpath = "//input[@type='button']")
	private WebElement searchbtn;
	
	@FindBy(xpath = "//div//a[text()='Payment details']")
	private WebElement paymentdetails;
	
	@FindBy(xpath = "(((//table[@class='pay_align'])[1]//tr)[1]//td)[3]")
	private WebElement instantnoofpassenger;
	
	@FindBy(xpath = "(((//table[@class='pay_align'])[1]//tr)[2]//td)[3]")
	private WebElement instantacceptedfare;
	
	@FindBy(xpath = "(((//table[@class='pay_align'])[2]//tr)[1]//td)[3]")
	private WebElement instanttotalfare;
	
	@FindBy(xpath = "(((//table[@class='pay_align'])[2]//tr)[2]//td)[3]")
	private WebElement instantpnr;
	
	@FindBy(xpath = "//select[@id='bankName']")
	private WebElement nameofbank;
	
	@FindBy(xpath = "//input[@id='receiptNumberField']")
	private WebElement receiptnumber;
	
	@FindBy(xpath = "//table[@class='table pay-bill']//tbody//tr//td//div//p//a[@aria-label='Select date']")
	private WebElement paymentdate;
	
	@FindBy(xpath = "//input[@id='paymentSubmit']")
	private WebElement paymentsubmitbtn;
	
	@FindBy(xpath = "//input[@name='requestMasterId']")
	private WebElement financereqidsearch;
	
	@FindBy(xpath = "(//div//em//button[@type='button'])[1]")
	private WebElement financesearchbtn;
	
	@FindBy(xpath = "(//div//em//button[@type='button'])[2]")
	private WebElement financeresetbtn;
	
	@FindBy(xpath = "((//table[@class='x-grid-table x-grid-table-resizer']//tr)[2]//td)[13]//div//img")
	private WebElement financepaymentprocess;
	
	@FindBy(xpath = "(//span[text()='Submit'])")
	private WebElement financeapprovebtn;
	
	
	
	@FindBy(xpath = "//div[@class='searching-flights-panel']//a[text()='Passenger details']")
	private WebElement passengerdetails;
	
	
	@FindBy(xpath = "((//table)[2]//tr//td//a[@class='link pnr-detail-show'])[1]")
	private WebElement updatenamelist;

	@FindBy(xpath = "((//table)[2]//tr//td//a[@class='link pnr-detail-show'])[2]")
	private WebElement updatenamelistSecondPNR;
	
	
	
	
	public WebElement getUpdatenamelistSecondPNR() {
		return updatenamelistSecondPNR;
	}


	@FindAll({
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)[3]//td)[5]//a[@class='link pnr-detail-show']"),
	@FindBy(xpath = "(//table[@class='table flight-details-view'])[2]//tr[2]//td[5]//a[@class='link pnr-detail-show']")
	})
	private WebElement updatenamelist1;
	
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//a)[2]")
	private WebElement updatenamelist2;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)[3]//td)[5]//a[@class='link pnr-detail-show']")
	private WebElement updatenamelist3;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)[4]//td)[5]//a[@class='link pnr-detail-show']")
	private WebElement seriesroundtripnamelistgrp2;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)[6]//td)[5]//a[@class='link pnr-detail-show']")
	private WebElement seriesroundtripnamelistgrp3;
	
	
	@FindBy(xpath = "//div//a[@id='addPassengerUploadLink']")
	private WebElement fileselectnamelist;
	
	
	@FindBy(xpath = "//input[contains(@name,'sendPassengerDetails')]\r\n" + 
			"")
	private WebElement savebtnnamelist;
	
	
	@FindBy(xpath = "//div[@class='relative view-request-table']//a[text()='View details']")
	private WebElement viewbookingprocess;
	
	
	@FindBy(xpath = "(//input[@type='button'])[2]")
	private WebElement issueticketbtn;
	
	
	@FindBy(xpath = "//div[@class='relative view-request-table']//a[@title='Click here to view the details of request GRP02310']")
	private WebElement farequoteviewdetailsbtn;
	
	
	
	@FindBy(xpath = "//div//div//a//span[@id='totalFare']")
	private WebElement farequotedonewaytotalfare;
	
	@FindBy(xpath = "//div//div//a//span[@id='perAdultTotalFare']")
	private WebElement farequotedonewayperpaxfare;
	
	@FindBy(xpath = "(//input[@type='checkbox'])[1]")
	private WebElement farequotedagreecheckbox;
	
	@FindBy(xpath = "//input[@value='Accept']")
	private WebElement farequoatedacceptbtn;
	
	@FindBy(xpath = "//input[@id='negotiationFareView']")
	private WebElement farequotednegociatebtn;
	
	@FindBy(xpath ="(//p//label//i[@class='fa fa-circle-thin'])[1]")
	private WebElement seriesfareacceptcheckbox;
	
	@FindBy(xpath ="(//p//label//i[@class='fa fa-circle-thin'])[2]")
	private WebElement seriesfarenegociatecheckbox;
	
	@FindBy(xpath = "(//input[@name='termsAndConditionsAggree'])[1]")
	private WebElement seriesfarequatedtermscheckbox;
	
	@FindBy(xpath = "(//input[@type='button'])[2]")
	private WebElement seriesfareacceptsubmitbtn;
	
	@FindBy(xpath = "(//div//div//p[@class='req-p acc-click'])[1]")
	private WebElement seriesairliegroup2;
	
	@FindBy(xpath = "(//div//div//p[@class='req-p acc-click'])[2]")
	private WebElement seriesairliegroup3;
	
	@FindBy(xpath = "(//a//em[@class='infi-icon_42_tick'])[2]")
	private WebElement seriesairlinegroup2flight;

	@FindBy(xpath = "(//a//em[@class='infi-icon_42_tick'])[3]")
	private WebElement seriesairlinegroup3flight;
	
	@FindBy(xpath = "(//td//a[@class='link pnr-detail-show'])[2]")
	private WebElement seriesissueticket2;
		
	@FindBy(xpath = "(//td//a[@class='link pnr-detail-show'])[3]")
	private WebElement seriesissueticket3;
	
	@FindBy(xpath = "(//span[@class='x-tab-inner'])[2]")
	private WebElement seriesSuperAdminflightselectsector2;
	
	@FindBy(xpath = "//div//div//a[text()='Run batch now']")
	private WebElement batchrun;
	
	
	@FindBy(xpath = "(//em//button//span[@class='x-btn-inner'])[9]")
	private WebElement batchrunnedalert;
	
	@FindBy(xpath = "(//table[@class='table flight-details-view'])[2]//tr[2]//td[5]//a[@class='link pnr-detail-show']")
	private WebElement conferenceonewayaddpassenger2;
	
	@FindBy(xpath = "(//table[@class='table flight-details-view'])[2]//tr[3]//td[5]//a[@class='link pnr-detail-show']")
	private WebElement conferenceroundtripaddpassenger2;
	
	
	@FindBy(xpath = "//input[@id='queryBoxRequestMasterId']")
	private WebElement UpsizeReqIDtextBox;
	
	@FindBy(xpath = "//div[@class='searching-flights-panel']//a[text()='Upsize ']")
	private WebElement upsizebtn;
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm'])//td[5]//a)[1]")
	private WebElement upsizebtnFareAccept;
	
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-PC table-responsive-sm'])//td[5]//a)[1]")
	private WebElement upsizebtnAfterPaymentcompleted;
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-PC table-responsive-sm'])//td[5]//a)[1]")
	private WebElement upsizebtnAfterpayment;
	
	@FindBy(xpath = "//div//input[@name='noOfAdult']")
	private WebElement noofadditionalAdults;
	
	
	@FindBy(xpath = "//div//input[@name='expectedFare']")
	private WebElement UpsizeExpectedfare;
	
	@FindBy(xpath = "//div//textarea[@name='remarks']")
	private WebElement UpsizeRemarks;
	
	@FindBy(xpath ="//button//span[contains(text(),'Raise')]")
	private WebElement UpsizeRaiseRequest;
	
	
	@FindBy(xpath = "(//div[@class='searching-flights-panel']//a[text()='Divide '])[1]")
	private WebElement dividebtn;
	
	@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm']//td[5]//a[@class='link '])")
	private WebElement dividebtnFareAccept;
	
	@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-PC table-responsive-sm']//td[5]//a[@class='link '])")
	private WebElement dividebtnAfterPaymentComplete;
	
	
	@FindBy(xpath = "//div[@id='newAdultCount-triggerWrap']//div[1][@role='button']")
	private WebElement dividenoofpax;
	
	@FindBy(xpath = "//div//textarea[@name='userRemarks']")
	private WebElement divideRemarks;
	
	@FindBy(xpath = "//div//em//button//span[text()='Divide request']")
	private WebElement divideReqbtn;
	
	@FindBy(xpath = "((//table)[2]//td[5]//a)[1]")
	private WebElement divideAlertlink;
	
	@FindBy(xpath = "//div[@id='newAdultCount-triggerWrap']//div[2][@role='button']")
	private WebElement downsizenumbersbtn;
	
	@FindBy(xpath = "//div//textarea[@name='userRemarks']")
	private WebElement downsizeRemarks;
	
	@FindBy(xpath = "//div//em//button//span[text()='Send request']")
	private WebElement downsizeReqBtn;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)//td//a[text()=' Divide '])[1]")
	private WebElement conferenceDivideGroup1link;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)//td//a[text()=' Divide '])[2]")
	private WebElement conferenceDivideGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[5]//td[4]//a")
	private WebElement conferenceUpsizeGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[2]//td[5]//a")
	private WebElement conferenceDivideAfterfareAcceptGroup1link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[5]//td[5]//a")
	private WebElement conferenceDivideAfterFareAcceptGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement conferenceRoundtripDivideAfterFareAcceptGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement conferenceRoundTrippDivideGroup2link;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)//td//a[text()=' Downsize '])[1]")
	private WebElement conferenceDownsizeGroup1link;
	
	@FindBy(xpath = "(((//table[@class='table flight-details-view'])[2]//tr)//td//a[text()=' Downsize '])[2]")
	private WebElement conferenceDownsizeGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[4]//a")
	private WebElement conferenceRoundtripDownsizegroup2;
	
	@FindBy(xpath = "(//div[@class='searching-flights-panel']//a[text()='Divide '])[1]")
	private WebElement seriesdividebtn;
	
	@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-AN table-responsive-sm']//td[5]//a[@class='link '])")
	private WebElement seriesdividelink;
	
	@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm']//td[5]//a[@class='link '])")
	private WebElement seriesdividelinkAfterfareaccept;
	
	@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm']//td[5]//a[@class='link '])[1]")
	private WebElement seriesDownsizeBtnAfterFareAccept;
	
	@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-PC table-responsive-sm']//td[5]//a[@class='link '])[1]")
	private WebElement seriesDownsizeBtnAfterPayment;
	
	@FindBy(xpath = "(((//table[contains(@class,'table flight-details')])[2]//tr)//td//a[text()=' Divide '])[1]")
	private WebElement seriesdividegroup1;
	
	@FindBy(xpath = "(((//table[contains(@class,'table flight-details')])[2]//tr)//td//a[text()=' Divide '])[2]")
	private WebElement seriesdividegroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[9]//td[5]//a")
	private WebElement seriesdividegroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[2]//td[5]//a")
	private WebElement seriesdivideAfterFareAcceptgroup1;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[5]//td[5]//a")
	private WebElement seriesdivideAfterFareAcceptgroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement seriesdivideAfterFAreAccceptgroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[4]//a")
	private WebElement seriesroundtripdownsizegroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement seriesroundtripdownsizeAfterFareAcceptgroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[14]//td[4]//a")
	private WebElement seriesroundtripdownsizegroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[14]//td[5]//a")
	private WebElement seriesroundtripdownsizeAfterFareAcceptgroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[12]//td[4]//a")
	private WebElement seriesroundtripdividegroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[18]//td[4]//a")
	private WebElement seriesroundtripdividegroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[2]//td[4]//span//a[text()=' Max of 2 Divide request reached ']")
	private WebElement seriesdivideassertmsg;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[2]//td[5]//span//a[text()=' Max of 2 Divide request reached ']")
	private WebElement seriesdivideassertmsgAfterFareAccept;
	
	@FindBy(xpath ="((//table[@class='table flight-details-view'])[2]//tr)[2]//td[4]//span//a[text()=' Max of 2 downsize request reached ']")
	private WebElement seriesdownsizeassertmsg;
	
	
	@FindBy(xpath ="((//table[@class='table flight-details-view'])[2]//tr)[2]//td[5]//span//a[text()=' Max of 2 downsize request reached ']")
	private WebElement seriesdownsizeAfterFareAcceptassertmsg;
	
	@FindBy(xpath = "(((//table[contains(@class,'table flight-details')])[2]//tr)//td//a[text()='Upsize '])[1]")
	private WebElement seriesupsizegroup1;
	
	@FindBy(xpath = "(((//table[contains(@class,'table flight-details')])[2]//tr)//td//a[text()='Upsize '])[2]")
	private WebElement seriesupsizegroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement seriesRoundtripupsizeafterfareaccecptgroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement seriesupsizeafterfareaccecptgroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[14]//td[5]//a")
	private WebElement seriesRoundtripupsizeafterfareaccecptgroup3;
	
	
	@FindBy(xpath = "(//table//tr//td//a[text()='Upsize '])[1]")
	private WebElement conferenceupsizeGroup1link;
	
	@FindBy(xpath = "(//table//tr//td//a[text()='Upsize '])[2]")
	private WebElement conferenceupsizeGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement conferenceRoundtripupsizeAfterFareAcceptGroup2link;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[12]//td[5]//a")
	private WebElement conferenceRoundtripupsizeAfterPaymentCompletedGroup2link;
	
	@FindAll({
		@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm'])[1]//td[5]//a[1]"),
		@FindBy(xpath = "(//table[@class='slide-parent table view-request-table relative text-center status-AN table-responsive-sm'])[1]//td[5]//a[1]"),
		@FindBy(xpath = "((//table)[2]//td[5]//a)[1]")
	})
	private WebElement adhocDivideAlertmsg;
	
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[2]//td[5]//a")
	private WebElement seriesdivideafterfareaccecptgroup1;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[5]//td[5]//a")
	private WebElement seriesdivideafterfareaccecptgroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement seriesdivideafterfareaccecptgroup3;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[2]//td[5]//a")
	private WebElement seriesdivideRoundtripafterfareaccecptgroup1;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[8]//td[5]//a")
	private WebElement seriesdivideRoundtripafterfareaccecptgroup2;
	
	@FindBy(xpath = "((//table[@class='table flight-details-view'])[2]//tr)[14]//td[5]//a")
	private WebElement seriesdivideRoundtripafterfareaccecptgroup3;
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm']//td[5]//a[@class='link ']))[1]")
    private WebElement downsizebtnFareAccept;	
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-PC table-responsive-sm']//td[5]//a[@class='link ']))[1]")
    private WebElement downsizebtnPaymentcompleted;	
	
	@FindBy(xpath = "//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm']//tr[1]//td[5]//a")
	private WebElement changeitnerybtn;
	
	@FindBy(xpath = "//a[@title='Modify']")
	private WebElement modifybtn;
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-AN table-responsive-sm']//td[5]//a[@class='link ']))[1]")
	private WebElement dividebtnfarequote;
	
	
	@FindBy(xpath = "//a[@class='subLink slide-open link']")
	private WebElement childiddroplink;
	
	@FindBy(xpath = "//a[@class='subLink slide-open link clone']")
	private WebElement childiddroplink1;
	
	@FindAll({
	@FindBy(xpath = "//a[@title=\\\"Click here to change the itinerary of request \"+reqid+\"\\\"]"),
	@FindBy(xpath = "//a[@title=\\\"Click here to view the details of request \"+reqid+\"\\\"]")
	})
	private WebElement childidlink;
	
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-NJ table-responsive-sm']//td[5]//a[@class='link ']))[1]")
	private WebElement dividebtn1;
	
	@FindBy(xpath = "((//table[@class='slide-parent table view-request-table relative text-center status-RQ table-responsive-sm'])//td[5]//a)[1]")
	private WebElement upsizebtnnew;
	
	@FindBy(xpath = "//div[@class='searching-flights-panel']//a[text()='Downsize ']")
	private WebElement downsizebtn;
	
	@FindBy(xpath = "(//table[contains(@class,'table flight-details')])[2]//tr//td//a[text()=' Downsize ']")
	private WebElement seriesdownsizegroup1;
	
	@FindBy(xpath="//div//select[@name='ticketType']")
	private WebElement tickettype;
	
	@FindBy(xpath="((//table[@class='x-grid-table x-grid-table-resizer'])[5]//div)[2]")
	private WebElement seriesgroup1fareEdit;
	
	@FindBy(xpath="((//table[@class='x-grid-table x-grid-table-resizer'])[7]//div)[2]")
	private WebElement seriesReturngroup1fareEdit;
	
	
	
	
	
	
	
	
	
	

	
	
	
	public WebElement getSeriesReturngroup1fareEdit() {
		return seriesReturngroup1fareEdit;
	}

	public WebElement getSeriesgroup1fareEdit() {
		return seriesgroup1fareEdit;
	}

	public WebElement getSeriesdividebtn() {
		return seriesdividebtn;
	}

	public WebElement getSeriesdownsizegroup1() {
		return seriesdownsizegroup1;
	}

	public WebElement getDownsizebtn() {
		return downsizebtn;
	}

	public WebElement getUpsizebtnnew() {
		return upsizebtnnew;
	}

	public WebElement getDividebtn1() {
		return dividebtn1;
	}

	public WebElement getChildiddroplink1() {
		return childiddroplink1;
	}

	public WebElement getChildidlink() {
		return childidlink;
	}

	public WebElement getChildiddroplink() {
		return childiddroplink;
	}

	public WebElement getUpdatenamelist1() {
		return updatenamelist1;
	}

	public WebElement getUpdatenamelist2() {
		return updatenamelist2;
	}

	
	
	public WebElement getUpdatenamelist3() {
		return updatenamelist3;
	}

	public WebElement getRequestinfo() {
		return requestinfo;
	}

	public WebElement getViewrequest() {
		return viewrequest;
	}

	public WebElement getMakepayment() {
		return makepayment;
	}

	public WebElement getAddpassenger() {
		return addpassenger;
	}

	public WebElement getAddancillary() {
		return addancillary;
	}

	public WebElement getViewbooking() {
		return viewbooking;
	}

	public WebElement getModifyrequest() {
		return modifyrequest;
	}

	public WebElement getDownsize() {
		return downsize;
	}

	public WebElement getUpsize() {
		return upsize;
	}

	public WebElement getDivide() {
		return divide;
	}

	public WebElement getChangeitenery() {
		return changeitenery;
	}

	public WebElement getReqIdsearch() {
		return reqIdsearch;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getPaymentdetails() {
		return paymentdetails;
	}

	public WebElement getInstantnoofpassenger() {
		return instantnoofpassenger;
	}

	public WebElement getInstantacceptedfare() {
		return instantacceptedfare;
	}

	public WebElement getInstanttotalfare() {
		return instanttotalfare;
	}

	public WebElement getInstantpnr() {
		return instantpnr;
	}

	public WebElement getNameofbank() {
		return nameofbank;
	}

	public WebElement getReceiptnumber() {
		return receiptnumber;
	}
	
	
	public WebElement getPaymentdate() {
		return paymentdate;
	}

	public WebElement getPaymentsubmitbtn() {
		return paymentsubmitbtn;
	}

	public WebElement getFinancereqidsearch() {
		return financereqidsearch;
	}

	public WebElement getFinancesearchbtn() {
		return financesearchbtn;
	}

	public WebElement getFinanceresetbtn() {
		return financeresetbtn;
	}

	public WebElement getFinancepaymentprocess() {
		return financepaymentprocess;
	}

	public WebElement getFinanceapprovebtn() {
		return financeapprovebtn;
	}

	public WebElement getPassengerdetails() {
		return passengerdetails;
	}

	public WebElement getUpdatenamelist() {
		return updatenamelist;
	}

	public WebElement getFileselectnamelist() {
		return fileselectnamelist;
	}

	public WebElement getSavebtnnamelist() {
		return savebtnnamelist;
	}

	public WebElement getViewbookingprocess() {
		return viewbookingprocess;
	}

	public WebElement getIssueticketbtn() {
		return issueticketbtn;
	}

	public WebElement getFarequoteviewdetailsbtn() {
		return farequoteviewdetailsbtn;
	}

	public WebElement getFarequotedonewaytotalfare() {
		return farequotedonewaytotalfare;
	}

	public WebElement getFarequotedonewayperpaxfare() {
		return farequotedonewayperpaxfare;
	}

	public WebElement getFarequotedagreecheckbox() {
		return farequotedagreecheckbox;
	}

	public WebElement getFarequoatedacceptbtn() {
		return farequoatedacceptbtn;
	}

	public WebElement getFarequotednegociatebtn() {
		return farequotednegociatebtn;
	}

	public WebElement getTickettype() {
		return tickettype;
	}

	
	public WebElement getSeriesairlinegroup2flight() {
		return seriesairlinegroup2flight;
	}

	public WebElement getSeriesairlinegroup3flight() {
		return seriesairlinegroup3flight;
	}

	public WebElement getSeriesairliegroup2() {
		return seriesairliegroup2;
	}

	public WebElement getSeriesairliegroup3() {
		return seriesairliegroup3;
	}

	public WebElement getSeriesfareacceptcheckbox() {
		return seriesfareacceptcheckbox;
	}

	public WebElement getSeriesfarequatedtermscheckbox() {
		return seriesfarequatedtermscheckbox;
	}

	public WebElement getSeriesfareacceptsubmitbtn() {
		return seriesfareacceptsubmitbtn;
	}

	public WebElement getSeriesissueticket2() {
		return seriesissueticket2;
	}

	public WebElement getSeriesissueticket3() {
		return seriesissueticket3;
	}

	public WebElement getSeriesSuperAdminflightselectsector2() {
		return seriesSuperAdminflightselectsector2;
	}

	public WebElement getSeriesroundtripnamelistgrp2() {
		return seriesroundtripnamelistgrp2;
	}

	public WebElement getSeriesroundtripnamelistgrp3() {
		return seriesroundtripnamelistgrp3;
	}

	public WebElement getBatchrun() {
		return batchrun;
	}

	public WebElement getBatchrunnedalert() {
		return batchrunnedalert;
	}

	public WebElement getConferenceonewayaddpassenger2() {
		return conferenceonewayaddpassenger2;
	}

	public WebElement getConferenceroundtripaddpassenger2() {
		return conferenceroundtripaddpassenger2;
	}


	
	public WebElement getUpsizebtn() {
		return upsizebtn;
	}

	public WebElement getNoofadditionalAdults() {
		return noofadditionalAdults;
	}

	public WebElement getUpsizeExpectedfare() {
		return UpsizeExpectedfare;
	}

	public WebElement getUpsizeRemarks() {
		return UpsizeRemarks;
	}

	public WebElement getUpsizeRaiseRequest() {
		return UpsizeRaiseRequest;
	}

	public WebElement getUpsizeReqIDtextBox() {
		return UpsizeReqIDtextBox;
	}

	public WebElement getDividebtn() {
		return dividebtn;
	}

	public WebElement getDividenoofpax() {
		return dividenoofpax;
	}

	public WebElement getDivideRemarks() {
		return divideRemarks;
	}

	public WebElement getDivideReqbtn() {
		return divideReqbtn;
	}

	public WebElement getDivideAlertlink() {
		return divideAlertlink;
	}

	public WebElement getDownsizenumbersbtn() {
		return downsizenumbersbtn;
	}

	public WebElement getDownsizeRemarks() {
		return downsizeRemarks;
	}

	public WebElement getDownsizeReqBtn() {
		return downsizeReqBtn;
	}

	public WebElement getConferenceDivideGroup1link() {
		return conferenceDivideGroup1link;
	}

	public WebElement getConferenceDivideGroup2link() {
		return conferenceDivideGroup2link;
	}

	public WebElement getConferenceDownsizeGroup1link() {
		return conferenceDownsizeGroup1link;
	}

	public WebElement getConferenceDownsizeGroup2link() {
		return conferenceDownsizeGroup2link;
	}

	public WebElement getConferenceRoundTrippDivideGroup2link() {
		return conferenceRoundTrippDivideGroup2link;
	}

	public WebElement getConferenceRoundtripDownsizegroup2() {
		return conferenceRoundtripDownsizegroup2;
	}

	public WebElement getSeriesdividegroup1() {
		return seriesdividegroup1;
	}

	public WebElement getSeriesdividegroup2() {
		return seriesdividegroup2;
	}

	public WebElement getSeriesdividegroup3() {
		return seriesdividegroup3;
	}

	
	
	
	public WebElement getSeriesdownsizeAfterFareAcceptassertmsg() {
		return seriesdownsizeAfterFareAcceptassertmsg;
	}

	public WebElement getSeriesdividelink() {
		return seriesdividelink;
	}

	public WebElement getSeriesdivideassertmsg() {
		return seriesdivideassertmsg;
	}

	public WebElement getSeriesdownsizeassertmsg() {
		return seriesdownsizeassertmsg;
	}

	public WebElement getSeriesroundtripdownsizegroup2() {
		return seriesroundtripdownsizegroup2;
	}

	public WebElement getSeriesroundtripdownsizegroup3() {
		return seriesroundtripdownsizegroup3;
	}

	public WebElement getSeriesroundtripdividegroup2() {
		return seriesroundtripdividegroup2;
	}

	public WebElement getSeriesroundtripdividegroup3() {
		return seriesroundtripdividegroup3;
	}

	public WebElement getSeriesfarenegociatecheckbox() {
		return seriesfarenegociatecheckbox;
	}


	

	public WebElement getSeriesupsizegroup1() {
		return seriesupsizegroup1;
	}

	public WebElement getSeriesupsizegroup2() {
		return seriesupsizegroup2;
	}

	public WebElement getSeriesupsizeafterfareaccecptgroup3() {
		return seriesupsizeafterfareaccecptgroup3;
	}

	

	public WebElement getConferenceupsizeGroup1link() {
		return conferenceupsizeGroup1link;
	}

	public WebElement getConferenceupsizeGroup2link() {
		return conferenceupsizeGroup2link;
	}

	public WebElement getConferenceRoundtripupsizeAfterFareAcceptGroup2link() {
		return conferenceRoundtripupsizeAfterFareAcceptGroup2link;
	}

	public WebElement getAdhocDivideAlertmsg() {
		return adhocDivideAlertmsg;
	}

	public WebElement getSeriesdivideafterfareaccecptgroup1() {
		return seriesdivideafterfareaccecptgroup1;
	}

	public WebElement getSeriesdivideafterfareaccecptgroup2() {
		return seriesdivideafterfareaccecptgroup2;
	}

	public WebElement getSeriesdivideafterfareaccecptgroup3() {
		return seriesdivideafterfareaccecptgroup3;
	}

	public WebElement getSeriesdividelinkAfterfareaccept() {
		return seriesdividelinkAfterfareaccept;
	}

	public WebElement getSeriesdivideassertmsgAfterFareAccept() {
		return seriesdivideassertmsgAfterFareAccept;
	}

	public WebElement getSeriesdivideRoundtripafterfareaccecptgroup1() {
		return seriesdivideRoundtripafterfareaccecptgroup1;
	}

	public WebElement getSeriesdivideRoundtripafterfareaccecptgroup2() {
		return seriesdivideRoundtripafterfareaccecptgroup2;
	}

	public WebElement getSeriesdivideRoundtripafterfareaccecptgroup3() {
		return seriesdivideRoundtripafterfareaccecptgroup3;
	}

	
	
	
	public WebElement getSeriesroundtripdownsizeAfterFareAcceptgroup2() {
		return seriesroundtripdownsizeAfterFareAcceptgroup2;
	}

	public WebElement getSeriesroundtripdownsizeAfterFareAcceptgroup3() {
		return seriesroundtripdownsizeAfterFareAcceptgroup3;
	}

	public WebElement getConferenceDivideAfterfareAcceptGroup1link() {
		return conferenceDivideAfterfareAcceptGroup1link;
	}

	public WebElement getConferenceDivideAfterFareAcceptGroup2link() {
		return conferenceDivideAfterFareAcceptGroup2link;
	}

	public WebElement getConferenceRoundtripDivideAfterFareAcceptGroup2link() {
		return conferenceRoundtripDivideAfterFareAcceptGroup2link;
	}

	public WebElement getDownsizebtnFareAccept() {
		return downsizebtnFareAccept;
	}

	
	
	public WebElement getDividebtnFareAccept() {
		return dividebtnFareAccept;
	}

	public WebElement getSeriesDownsizeBtnAfterFareAccept() {
		return seriesDownsizeBtnAfterFareAccept;
	}

	public WebElement getSeriesdivideAfterFareAcceptgroup1() {
		return seriesdivideAfterFareAcceptgroup1;
	}

	public WebElement getSeriesdivideAfterFareAcceptgroup2() {
		return seriesdivideAfterFareAcceptgroup2;
	}

	public WebElement getSeriesdivideAfterFAreAccceptgroup3() {
		return seriesdivideAfterFAreAccceptgroup3;
	}

	public WebElement getUpsizebtnAfterpayment() {
		return upsizebtnAfterpayment;
	}

	public WebElement getConferenceUpsizeGroup2link() {
		return conferenceUpsizeGroup2link;
	}

	public WebElement getSeriesRoundtripupsizeafterfareaccecptgroup2() {
		return seriesRoundtripupsizeafterfareaccecptgroup2;
	}

	public WebElement getSeriesRoundtripupsizeafterfareaccecptgroup3() {
		return seriesRoundtripupsizeafterfareaccecptgroup3;
	}

	public WebElement getUpsizebtnAfterPaymentcompleted() {
		return upsizebtnAfterPaymentcompleted;
	}

	public WebElement getConferenceRoundtripupsizeAfterPaymentCompletedGroup2link() {
		return conferenceRoundtripupsizeAfterPaymentCompletedGroup2link;
	}

	public WebElement getDividebtnAfterPaymentComplete() {
		return dividebtnAfterPaymentComplete;
	}

	public WebElement getSeriesDownsizeBtnAfterPayment() {
		return seriesDownsizeBtnAfterPayment;
	}

	public WebElement getDownsizebtnPaymentcompleted() {
		return downsizebtnPaymentcompleted;
	}

	public WebElement getChangeitnerybtn() {
		return changeitnerybtn;
	}

	public WebElement getModifybtn() {
		return modifybtn;
	}

	public WebElement getUpsizebtnFareAccept() {
		return upsizebtnFareAccept;
	}

	public WebElement getDividebtnfarequote() {
		return dividebtnfarequote;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
