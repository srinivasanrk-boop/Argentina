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

public class TC_11_Update extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
		
		
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(2, 11, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}
    // Set payment value as 100% in contract
	//@Test(priority = 1)
	private void oneWayRequest() throws Throwable {
		
		RequestRaising.AdhocOneWay(2, 11, 2);
	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocOneWay(getdata2xlsheet(2, 11, 2));
	}

	//@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(2, 11, 2));

	}
	
	
	@Test(priority = 4)
	private void divide1() throws Throwable {

		AdhocDivide ad = new AdhocDivide();
		ad.adhocDivide(getdata2xlsheet(2, 11, 2), 2, 11, 3);

	}

	//@Test(priority = 5)
	private void Payment() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 11, 2));

	}

    @Test(priority = 6)
	private void paymentApprove() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 11, 2));

	}

	@Test(priority = 7)
	private void addPassenger() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassenger(getdata2xlsheet(2, 11, 2));
	}

	@Test(priority = 8)
	private void issueTicket() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticket(getdata2xlsheet(2, 11, 2));

	}
	
	//Child request Process
	
	//@Test(priority = 9)
		private void ChildPayment() throws Throwable {

			MakePayment p = new MakePayment();
			p.makePaymentChildRequest(getdata2xlsheet(2, 11, 3));

		}

	    @Test(priority = 10)
		private void ChildpaymentApprove() throws Throwable {

			PaymentApprove pa = new PaymentApprove();
			pa.paymentApprove(getdata2xlsheet(2, 11, 3));

		}

	
}
