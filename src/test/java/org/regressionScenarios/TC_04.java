package org.regressionScenarios;

import org.classFiles.AddPassenger;
import org.classFiles.AdhocFareQuotedAccept;
import org.classFiles.IssueTicket;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class TC_04 extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}


	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {
		String reqid = getdata2xlsheet(2, 4, 2);

		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	//Set payment validity as 20% 30% and 50% in contract
	@Test(priority = 1)
	private void roundTripRequest() throws Throwable {

		RequestRaising.AdhocRoundTrip(2, 4, 2);

	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocRoundTrip(getdata2xlsheet(2, 4, 2));
	}

	//@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(2, 4, 2));
	}

	// @Test(priority = 4)
	private void Payment1() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 4, 2));	
	}
	//@Test(priority = 5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 4, 2));	
	}
	// @Test(priority = 6)
	private void Payment2() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 4, 2));	
	}
	//@Test(priority = 7)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 4, 2));	
	}
	// @Test(priority = 8)
	private void Payment3() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 4, 2));	
	}
	//@Test(priority = 9)
	private void paymentApprove3() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 4, 2));
	}
	//@Test(priority = 10)
	private void addPassenger() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassenger(getdata2xlsheet(2, 4, 2));
	}

	//@Test(priority = 11)
	private void issueTicket() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticket(getdata2xlsheet(2, 4, 2));

	}


}
