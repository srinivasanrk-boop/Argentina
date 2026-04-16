package org.generalFlow;

import java.time.Duration;

import org.classFiles.AirlineLogin;
import org.classFiles.ConferenceAddPassenger;
import org.classFiles.FareAccept;
import org.classFiles.IssueTicket;
import org.classFiles.Login;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesPayment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoConferenceRequest;
import org.pojoClass.PojoReqInfoModifyReq;
import org.pojoClass.PojoRequest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class ConferenceRoundTrip extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(0, 8, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	//@Test(priority = 1)
	private void ConferenceRoundtrip() throws Throwable {

		RequestRaising.ConferenceRoundTrip(0, 8, 2);
	}

	// @Test(priority = 2)
	private void processConferenceroundtrip() throws Throwable {

		ProcessRequest.ConferenceRoundTrip(getdata2xlsheet(0, 8, 2));

	}

	 //@Test(priority = 3)
	private void fareAccept() throws Throwable {

		FareAccept f = new FareAccept();
		f.conferenceFareAccept(getdata2xlsheet(0, 8, 2));

	}

	// @Test(priority = 4)
	private void paymentGroup1() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 8, 2));

	}

	// @Test(priority=5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 8, 2));
	}

     //@Test(priority = 6)
	private void paymentGroup2() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 8, 2));

	}

	// @Test(priority = 7)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 8, 2));
	}

	//@Test(priority = 8)
	private void addPassengerGroup1() throws Throwable, Throwable {

		ConferenceAddPassenger ad = new ConferenceAddPassenger();
		ad.addpassengerGroup1(getdata2xlsheet(0, 8, 2));

	}

	//@Test(priority = 9)
	private void addPassengerGroup2() throws Throwable, Throwable {

		ConferenceAddPassenger ad = new ConferenceAddPassenger();
		ad.addpassengerGroup2(getdata2xlsheet(0, 8, 2));

	}

	@Test(priority = 10)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup1(getdata2xlsheet(0, 8, 2));

	}

	@Test(priority = 11)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(0, 8, 2));

	}

}
