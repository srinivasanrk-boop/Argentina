package org.regressionScenarios;

import org.classFiles.AddPassenger;
import org.classFiles.AdhocFareQuotedAccept;
import org.classFiles.AdhocUpsize;
import org.classFiles.IssueTicket;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesAddPassenger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class TC_23 extends BaseClass {
	
	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}


	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {
		String reqid = getdata2xlsheet(2, 23, 2);

		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}
	//Passenger count should be more than 50
	//@Test(priority = 1)
	private void roundTripRequest() throws Throwable {

		RequestRaising.AdhocOneWay(2, 23, 2);

	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocOneWay(getdata2xlsheet(2, 23, 2));
	}

	//@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(2, 23, 2));
	}


	// @Test(priority = 5)
	private void Payment() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 23, 2));

	}

	//@Test(priority = 6)
	private void paymentApprove() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 23, 2));

	}

	//@Test(priority = 7)
	private void addPassenger1() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassenger(getdata2xlsheet(2, 23, 2));
	}
	//@Test(priority = 8)
	private void addPassenger2() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassengersecondPNR(getdata2xlsheet(2, 23, 2));
	}

	//@Test(priority = 9)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticket(getdata2xlsheet(2, 23, 2));

	}
	@Test(priority = 10)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(2, 23, 2));

	}
	

}
