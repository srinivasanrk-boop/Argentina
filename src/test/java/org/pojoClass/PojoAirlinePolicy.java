package org.pojoClass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.utilities.BaseClass;

public class PojoAirlinePolicy extends BaseClass {
	
	
	
	public PojoAirlinePolicy() {
		PageFactory.initElements(driver,this);
	}
	
	

	@FindBy(xpath = "//ul//li//a[@id='settingsMenu']")
	private WebElement setting;
	
	
	@FindBy(xpath = "//ul//li//a[text()=' Contract manager ']")
	private WebElement contractmanager;
	
	@FindBy(xpath = "//ul//li//a[text()=' SSR/Anc ']")
	private WebElement ssr;
	
	@FindBy(xpath = "//ul//li//a[text()=' Name update ']")
	private WebElement nameupdate;
	
	
	@FindBy(xpath = "//ul//li//a[text()=' Negotiation policy ']")
	private WebElement negogiationpolicy;
	
	
	@FindBy(xpath = "//ul//li//a[text()=' Auto pilot policy ']")
	private WebElement autopilotpolicy;
	
	
	@FindBy(xpath = "//ul//li//a[text()=' Prediction policy ']")
	private WebElement predictionpolicy;
	
	
	@FindBy(xpath = "//div//em//button//span[text()='Create']")
	private WebElement create;
	
	
	@FindBy(xpath = "//input[@name='policyName_NEGOTIATIONPOLICY']")
	private WebElement policyname;
	
	@FindBy(xpath = "//input[@name='startDate_NEGOTIATIONPOLICY']")
	private WebElement effectivedate;
	
	
	@FindBy(xpath = "//input[@name='endDate_NEGOTIATIONPOLICY']")
	private WebElement discontinuedate;
	
	@FindBy(xpath = "(//div//div//div//div[@class='x-trigger-index-0 x-form-trigger x-form-spinner-up x-unselectable'])[4]")
    private WebElement neogotitionlimitincreasee;
	
	@FindBy(xpath = "//div//div//div//div//ul//li[text()='Travel agency']")
	private WebElement availableselect;
	
			
	@FindBy(xpath = "(//input[@placeholder='condition'])[29]")
	private WebElement travelagencycondition;
		
	@FindBy(xpath = "//input[@placeholder='Travel agency']")
	private WebElement travelagencytextbox;
	
	@FindBy(xpath = "//div//em//button//span[text()='Submit']")
	private WebElement policysubmitbtn;
	
	@FindBy(xpath = "//input[@name='policyName_AUTOPILOTPOLICY']")
	private WebElement autopilotpolicyname;
	
	@FindBy(xpath = "//input[@name='startDate_AUTOPILOTPOLICY']")
	private WebElement autopiloteffectivedate;
	
	@FindBy(xpath = "//input[@name='endDate_AUTOPILOTPOLICY']")
	private WebElement autopilotdiscontinuedate;
	
	@FindBy(xpath = "(//input[@placeholder='Select'])[6]")
	private WebElement autopilotprocesstype;
	
	@FindBy(xpath = "//div//div//div//span[text()='Policy created successfully']")
	private WebElement policycreatedalertmsg;
	
	
	@FindBy(xpath = "(//input[@class='x-form-field x-form-text x-form-empty-field'])[1]")
	private WebElement policynameSearchbox;
	
	
	@FindBy(xpath = "//div//em//button//span[text()='Search']")
	private WebElement searchbtn;
	
	
	@FindBy(xpath = "//div//em//button//span[text()='Reset']")
	private WebElement resetbtn;
	
	@FindBy(xpath = "((//table[@class='x-grid-table x-grid-table-resizer']//tr)[2]//td)[11]//div//img[@data-qtip='Delete']")
	private WebElement policydeletebtn;
	
	
	@FindBy(xpath = "//nav//div//a[@class='navbar-brand aegean-brand-logo pos-logo']//img[@alt='Click here for home page']")
	private WebElement homepagerefresh;
	
	@FindBy(xpath = "//ul//li//a[text()=' Create contract ']")
	private WebElement createcontractoption;
	
	@FindBy(xpath = "//ul//li//a[text()=' Map contract ']")
	private WebElement mapcontract;
	
	
	@FindBy(xpath = "//div//div//h4//a[@title='Create contract']")
	private WebElement createcontractbtn;
	
	@FindBy(xpath = "//input[@name='contractName']")
	private WebElement contractname;
	
	@FindBy(xpath = "//div//span//a[text()='Expand All ']")
	private WebElement contractexpandall;
	
	@FindBy(xpath = "//div//input[@id='adultsMax']")
	private WebElement contractadultmax;
	
	@FindBy(xpath = "//div//input[@id='adultsMin']")
	private WebElement contractadultmin;
	
	@FindBy(xpath = "//div//input[@id='infantMin']")
	private WebElement contractinfantmin;

	@FindBy(xpath = "//div//input[@id='infantMax']")
	private WebElement contractinfantmax;
	
	@FindBy(xpath = "//input[@id='focLimitInput']")
	private WebElement contractTCtextbox;
	
	@FindBy(xpath = "//input[@id='timeLimitDeparture']")
	private WebElement daysbeforedepature;
	
	@FindBy(id = "fareValidityInput")
	private WebElement contractfarevalidity;
	
	@FindBy(id = "paymentValidityInput")
	private WebElement contractpaymentvalidity;
	
	@FindBy(xpath = "//select[@id='matrixValidityType']")
	private WebElement contractvaliditytype;
	
	@FindBy(xpath = "//input[@id='paymentSlide']")
	private WebElement conttractpaymentpercentage;
	
	@FindBy(id = "nameListValidityInput")
	private WebElement contractnamelistvalidity;
	
	@FindBy(xpath = "//select[@id='nameListValidityType']")
	private WebElement contractnamelistvaliditytype;
	
	@FindBy(xpath = "//input[@title='Save']")
	private WebElement contractTimelimitsavebtn;
	
	@FindBy(xpath = "//input[@id='upsizeCount']")
	private WebElement contractUpsizeCount;
	
	@FindBy(xpath = "//div//select[@name='upsizeType']")
	private WebElement contractUpsizetype;
	
	@FindBy(xpath = "//input[@id='upsizeValue']")
	private WebElement contractUpsizeValue;
	
	@FindBy(xpath = "//input[@id='upsizeTimeLimitInput']")
	private WebElement contractUpsizeTimeLimit;
	
	@FindBy(xpath = "//input[@id='downsizeCount']")
	private WebElement contractDownSizeCount;
	
	@FindBy(xpath = "//select[@id='downsizeType']")
	private WebElement contractDownSizeType;
	
	@FindBy(xpath = "//input[@id='downsizeValue']")
	private WebElement contractDownSizeValue;
	
	@FindBy(xpath = "//input[@id='downsizeTimeLimitInput']")
	private WebElement contractDownSizeTimeLimit;
	
	@FindBy(xpath = "//input[@id='divideCount']")
	private WebElement contractDivideCount;
	
	@FindBy(xpath = "//input[@id='dividePax']")
	private WebElement contractDividePax;
	
	@FindBy(xpath = "//input[@id='divideTimeLimitInput']")
	private WebElement contractDivideTimelimit;
	
	@FindBy(xpath = "//input[@id='ssrCategoryInput_Meals']")
	private WebElement contractSSRMeals;
	
	@FindBy(xpath = "//input[@id='ssrCategoryInput_Baggage']")
	private  WebElement contractSSRBaggage;
	
	@FindBy(xpath = "//input[@id='ssrCategoryInput_Others']")
	private WebElement contractSSRothers;
	
	@FindBy(xpath = "//input[@id='ssrCategoryInput_Seat']")
	private WebElement contractSSRSeat;
	
	@FindBy(xpath = "//input[@id='ssrCategoryInput_Free SSR']")
	private WebElement contractSSRFreeSSr;
	
	@FindBy(xpath = "//input[@id='contractManagerAccountCode']")
	private WebElement contractAccountCode;
	
	@FindBy(xpath = "//input[@id='contractManagerFareBasisCode']")
	private WebElement contractfarebasiscode;
	
	@FindBy(xpath = "//input[@id='showContract']")
	private WebElement contractCreatebtn;
	
	@FindBy(xpath ="(//input[@placeholder='Select'])[7]")
	private WebElement contractmatrixtextbox;
	
	@FindBy(xpath = "//input[@name='policyName_CONTRACTMANAGER']")
	private WebElement contractpolicyname;
	
	@FindBy(xpath = "//input[@name='startDate_CONTRACTMANAGER']")
	private WebElement contracteffectivedate;
	
	@FindBy(xpath = "//input[@name='endDate_CONTRACTMANAGER']")
	private WebElement contractdiscontinuedate;
	
	@FindBy(xpath = "(//input[@placeholder='Select'])[7])")
	private WebElement contractmatrix;
	
	@FindBy(xpath = "//div//div//input[@name='penalityValue']")
	private WebElement penaltyvalue;
	
	@FindBy(xpath = "//a[@class='subLink slide-open link clone']")
	private WebElement childidbtn;
	
	
	@FindBy(xpath = "(lass='slide-parent table view-request-table relative text-center status-AN table-responsive-sm']//td[7]//a)[2]")
	private WebElement childidbtn1;
	
	@FindBy(xpath = "//a[@class='subLink slide-open link']")
	private WebElement childbtn2;
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public WebElement getChildbtn2() {
		return childbtn2;
	}

	public WebElement getChildidbtn1() {
		return childidbtn1;
	}

	public WebElement getSetting() {
		return setting;
	}

	public WebElement getContractmanager() {
		return contractmanager;
	}

	public WebElement getSsr() {
		return ssr;
	}

	public WebElement getNameupdate() {
		return nameupdate;
	}

	public WebElement getNegogiationpolicy() {
		return negogiationpolicy;
	}

	public WebElement getAutopilotpolicy() {
		return autopilotpolicy;
	}

	public WebElement getPredictionpolicy() {
		return predictionpolicy;
	}

	public WebElement getCreate() {
		return create;
	}

	public WebElement getPolicyname() {
		return policyname;
	}

	public WebElement getEffectivedate() {
		return effectivedate;
	}

	public WebElement getDiscontinuedate() {
		return discontinuedate;
	}

	public WebElement getNeogotitionlimitincreasee() {
		return neogotitionlimitincreasee;
	}

	public WebElement getAvailableselect() {
		return availableselect;
	}

	public WebElement getTravelagencycondition() {
		return travelagencycondition;
	}

	public WebElement getTravelagencytextbox() {
		return travelagencytextbox;
	}

	public WebElement getPolicysubmitbtn() {
		return policysubmitbtn;
	}

	public WebElement getAutopilotpolicyname() {
		return autopilotpolicyname;
	}

	public WebElement getAutopiloteffectivedate() {
		return autopiloteffectivedate;
	}

	public WebElement getAutopilotdiscontinuedate() {
		return autopilotdiscontinuedate;
	}

	public WebElement getAutopilotprocesstype() {
		return autopilotprocesstype;
	}

	public WebElement getPolicycreatedalertmsg() {
		return policycreatedalertmsg;
	}

	public WebElement getPolicynameSearchbox() {
		return policynameSearchbox;
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getResetbtn() {
		return resetbtn;
	}

	public WebElement getPolicydeletebtn() {
		return policydeletebtn;
	}

	public WebElement getHomepagerefresh() {
		return homepagerefresh;
	}

	public WebElement getCreatecontractoption() {
		return createcontractoption;
	}

	public WebElement getMapcontract() {
		return mapcontract;
	}

	public WebElement getCreatecontractbtn() {
		return createcontractbtn;
	}

	public WebElement getContractname() {
		return contractname;
	}

	public WebElement getContractexpandall() {
		return contractexpandall;
	}

	public WebElement getContractadultmax() {
		return contractadultmax;
	}

	public WebElement getContractadultmin() {
		return contractadultmin;
	}

	public WebElement getContractinfantmin() {
		return contractinfantmin;
	}

	public WebElement getContractinfantmax() {
		return contractinfantmax;
	}

	public WebElement getContractTCtextbox() {
		return contractTCtextbox;
	}

	public WebElement getDaysbeforedepature() {
		return daysbeforedepature;
	}

	public WebElement getContractfarevalidity() {
		return contractfarevalidity;
	}

	public WebElement getContractpaymentvalidity() {
		return contractpaymentvalidity;
	}

	public WebElement getContractvaliditytype() {
		return contractvaliditytype;
	}

	public WebElement getConttractpaymentpercentage() {
		return conttractpaymentpercentage;
	}

	public WebElement getContractnamelistvalidity() {
		return contractnamelistvalidity;
	}

	public WebElement getContractnamelistvaliditytype() {
		return contractnamelistvaliditytype;
	}

	public WebElement getContractTimelimitsavebtn() {
		return contractTimelimitsavebtn;
	}

	public WebElement getContractUpsizeCount() {
		return contractUpsizeCount;
	}

	public WebElement getContractUpsizetype() {
		return contractUpsizetype;
	}

	public WebElement getContractUpsizeValue() {
		return contractUpsizeValue;
	}

	public WebElement getContractUpsizeTimeLimit() {
		return contractUpsizeTimeLimit;
	}

	public WebElement getContractDownSizeCount() {
		return contractDownSizeCount;
	}

	public WebElement getContractDownSizeType() {
		return contractDownSizeType;
	}

	public WebElement getContractDownSizeValue() {
		return contractDownSizeValue;
	}

	public WebElement getContractDownSizeTimeLimit() {
		return contractDownSizeTimeLimit;
	}

	public WebElement getContractDivideCount() {
		return contractDivideCount;
	}

	public WebElement getContractDividePax() {
		return contractDividePax;
	}

	public WebElement getContractDivideTimelimit() {
		return contractDivideTimelimit;
	}

	public WebElement getContractSSRMeals() {
		return contractSSRMeals;
	}

	public WebElement getContractSSRBaggage() {
		return contractSSRBaggage;
	}

	public WebElement getContractSSRothers() {
		return contractSSRothers;
	}

	public WebElement getContractSSRSeat() {
		return contractSSRSeat;
	}

	public WebElement getContractSSRFreeSSr() {
		return contractSSRFreeSSr;
	}

	public WebElement getContractAccountCode() {
		return contractAccountCode;
	}

	public WebElement getContractCreatebtn() {
		return contractCreatebtn;
	}

	public WebElement getContractmatrixtextbox() {
		return contractmatrixtextbox;
	}

	public WebElement getContractpolicyname() {
		return contractpolicyname;
	}

	public WebElement getContracteffectivedate() {
		return contracteffectivedate;
	}

	public WebElement getContractdiscontinuedate() {
		return contractdiscontinuedate;
	}

	public WebElement getContractmatrix() {
		return contractmatrix;
	}

	public WebElement getContractfarebasiscode() {
		return contractfarebasiscode;
	}

	public WebElement getPenaltyvalue() {
		return penaltyvalue;
	}

	public WebElement getChildidbtn() {
		return childidbtn;
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
}
