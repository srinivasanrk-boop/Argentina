package org.regressionScenarios;

import org.classFiles.AddPassenger;
import org.classFiles.AdhocFareQuotedAccept;
import org.classFiles.AdhocUpsize;
import org.classFiles.IssueTicket;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesUpsize;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class TC_26 extends BaseClass {
	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}


	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {
		String reqid = getdata2xlsheet(2, 26, 2);

		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}
	//Passenger count should be more than 50
	//@Test(priority = 1)
	private void roundTripRequest() throws Throwable {

		RequestRaising.AdhocRoundTrip(2, 26, 2);

	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocRoundTrip(getdata2xlsheet(2, 26, 2));
	}

	//@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(2, 26, 2));
	}

	// @Test(priority = 4)
	private void Upsize1() throws Throwable {

		SeriesUpsize ap = new SeriesUpsize();
		ap.upsizeGroup1(getdata2xlsheet(2, 26, 2), 2, 26, 3);

	}

	// @Test(priority = 5)
	private void Payment() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 26, 2));

	}

	//@Test(priority = 6)
	private void paymentApprove() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 26, 2));

	}

	//@Test(priority = 7)
	private void addPassenger1() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassenger(getdata2xlsheet(2, 26, 2));
	}
	//@Test(priority = 8)
	private void addPassenger2() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassengersecondPNR(getdata2xlsheet(2, 26, 2));
	}

	//@Test(priority = 9)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticket(getdata2xlsheet(2, 26, 2));

	}
//	@Test(priority = 10)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(2, 26, 2));

	}
	//Child request process

	//@Test(priority = 11)
	private void processRequestChild() throws Throwable {

		ProcessRequest.AdhocRoundTrip(getdata2xlsheet(2, 26, 3));
	}

	//@Test(priority = 12)
	private void fareAcceptChild() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareacceptChildRequest(getdata2xlsheet(2, 26, 3));
	}
	//@Test(priority = 13)
	private void PaymentChild() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePaymentChildRequest(getdata2xlsheet(2, 26, 3));

	}

	//@Test(priority = 14)
	private void paymentApproveChild() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 26, 3));

	}

	@Test(priority = 15)
	private void addPassengerChild() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassengerChildReq(getdata2xlsheet(2, 26, 3));
	}

	@Test(priority = 16)
	private void issueTicketChild() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticketChild(getdata2xlsheet(2, 26, 3));

	}

}
