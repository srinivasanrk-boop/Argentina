package org.generalFlow;

import org.classFiles.ConferenceAddPassenger;
import org.classFiles.FareAccept;
import org.classFiles.IssueTicket;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesPayment;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class ConferenceOneWay extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
		mousecurserWait();
		gett2();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = "0";
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	@Test(priority = 1)
	private void ConferenceOnewayy() throws Throwable {

		RequestRaising.ConferenceOneWay(0, 7, 2);
	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.ConferenceOneWay(getdata2xlsheet(0, 7, 2));
	}

	// @Test(priority = 3)
	private void fareAccept() throws Throwable {

		FareAccept f = new FareAccept();
		f.conferenceFareAccept(getdata2xlsheet(0, 7, 2));

	}

	// @Test(priority = 4)
	private void paymentGroup1() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 7, 2));

	}

	// @Test(priority=5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 7, 2));
	}

	 //@Test(priority = 6)
	private void paymentGroup2() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 7, 2));

	}

	// @Test(priority = 7)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 7, 2));
	}

	// @Test(priority = 8)
	private void addPassengerGroup1() throws Throwable, Throwable {

		ConferenceAddPassenger ad = new ConferenceAddPassenger();
		ad.addpassengerGroup1(getdata2xlsheet(0, 7, 2));

	}

	// @Test(priority = 9)
	private void addPassengerGroup2() throws Throwable, Throwable {

		ConferenceAddPassenger ad = new ConferenceAddPassenger();
		ad.addpassengerGroup2(getdata2xlsheet(0, 7, 2));

	}

	//@Test(priority = 10)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup1(getdata2xlsheet(0, 7, 2));

	}

	//@Test(priority = 11)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(0, 7, 2));

	}

}
