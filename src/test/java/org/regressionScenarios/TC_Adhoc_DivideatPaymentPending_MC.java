package org.regressionScenarios;

import org.classFiles.AddPassenger;
import org.classFiles.AdhocDivide;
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

public class TC_Adhoc_DivideatPaymentPending_MC extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(2, 45, 2);

		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}
	}

	// Set payment validity as 15% 25% 10% and 50%
	//	@Test(priority = 1)
	private void multicityRequest() throws Throwable {

		RequestRaising.AdhocMultiCity(2, 45, 2);
	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocMulticity(getdata2xlsheet(2, 45, 2));
	}

	//@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(2, 45, 2));
	}

	//@Test(priority = 4)
	private void divide1() throws Throwable {

		AdhocDivide ad = new AdhocDivide();
		ad.adhocDivide(getdata2xlsheet(2, 45, 2), 2, 45, 3);

	}


	//@Test(priority = 5)
	private void Payment1() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 45, 2));
	}
	//@Test(priority = 6)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 45, 2));
	}
	//@Test(priority = 7)
	private void Payment2() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 45, 2));

	}
	//@Test(priority = 8)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 45, 2));
	}
	//@Test(priority = 9)
	private void addPassenger() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassenger(getdata2xlsheet(2, 45, 2));
	}
	//@Test(priority = 10)
	private void issueTicket() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticket(getdata2xlsheet(2, 45, 2));

	}
	//Child request process

	//@Test(priority = 11)
	private void ChildPayment1() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePaymentChildRequest(getdata2xlsheet(2, 45, 3));
	}
	//@Test(priority = 12)
	private void ChildpaymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 45, 3));
	}
	@Test(priority = 13)
	private void ChildaddPassenger() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassengerChildReq(getdata2xlsheet(2, 45, 3));
	}
	@Test(priority = 14)
	private void ChildissueTicket() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticketChild(getdata2xlsheet(2, 45, 3));

	}

}
