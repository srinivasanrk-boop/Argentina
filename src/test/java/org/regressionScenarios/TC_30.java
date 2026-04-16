package org.regressionScenarios;

import org.classFiles.IssueTicket;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesAddPassenger;
import org.classFiles.SeriesFareAccept;
import org.classFiles.SeriesPayment;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class TC_30 extends BaseClass {
	
	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(2, 30, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	//@Test(priority = 1)
	private void seriesOneWay() throws Throwable {

		RequestRaising.SeriesOneWay(2, 30, 2);
	}

	//@Test(priority = 2)
	private void approve() throws Throwable {

		ProcessRequest.SeriesOneWay(getdata2xlsheet(2, 30, 2));

	}

	//@Test(priority = 3)
	private void accept() throws Throwable {

		SeriesFareAccept sf = new SeriesFareAccept();
		sf.seriesFareAccept(getdata2xlsheet(2, 30, 2));

	}

	//@Test(priority = 4)
	private void paymentGroup1() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.SeriesSplitPNRpayment(getdata2xlsheet(2, 30, 2));

	}

	//@Test(priority=5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 30, 2));
	}

	//@Test(priority = 6)
	private void paymentGroup2() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(2, 30, 2));

	}
	
  // @Test(priority=7)
		private void paymentApprove2() throws Throwable {

			PaymentApprove pa = new PaymentApprove();
			pa.paymentApprove(getdata2xlsheet(2, 30, 2));
		}


	
	// @Test(priority = 8)
	private void addPassengerGroup1() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup1(getdata2xlsheet(2, 30, 2));
	}

	// @Test(priority = 9)
	private void addPassengerGroup2() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup2(getdata2xlsheet(2, 30, 2));
	}

	 //@Test(priority = 10)
	private void addPassengerGroup3() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup3(getdata2xlsheet(2, 30, 2));
	}

	// @Test(priority = 11)
	private void addPassengerGroup4() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup4(getdata2xlsheet(2, 30, 2));
	}

	// @Test(priority = 12)
	private void addPassengerGroup5() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup5(getdata2xlsheet(2, 30, 2));
	}

	// @Test(priority = 12)
		private void addPassengerGroup6() throws Throwable, Throwable {
			SeriesAddPassenger ad = new SeriesAddPassenger();
			ad.addpassengergroup6(getdata2xlsheet(2, 30, 2));
		}

		
		// @Test(priority = 12)
		private void addPassengerGroup7() throws Throwable, Throwable {
			SeriesAddPassenger ad = new SeriesAddPassenger();
			ad.addpassengergroup7(getdata2xlsheet(2, 30, 2));
		}

		
		// @Test(priority = 12)
		private void addPassengerGroup8() throws Throwable, Throwable {
			SeriesAddPassenger ad = new SeriesAddPassenger();
			ad.addpassengergroup8(getdata2xlsheet(2, 30, 2));
		}

		
		// @Test(priority = 12)
		private void addPassengerGroup9() throws Throwable, Throwable {
			SeriesAddPassenger ad = new SeriesAddPassenger();
			ad.addpassengergroup9(getdata2xlsheet(2, 30, 2));
		}

		
		// @Test(priority = 12)
		private void addPassengerGroup10() throws Throwable, Throwable {
			SeriesAddPassenger ad = new SeriesAddPassenger();
			ad.addpassengergroup10(getdata2xlsheet(2, 30, 2));
		}

		
	//@Test(priority = 13)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup1(getdata2xlsheet(2, 30, 2));

	}

	// @Test(priority = 14)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(2, 30, 2));

	}

	 //@Test(priority = 15)
	private void issueTicket3() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup3(getdata2xlsheet(2, 30, 2));

	}

   // @Test(priority = 16)
	private void issueTicket4() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup4(getdata2xlsheet(2, 30, 2));

	}

	// @Test(priority = 17)
	private void issueTicket5() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup5(getdata2xlsheet(2, 30, 2));

	}
	
	// @Test(priority = 17)
	private void issueTicket6() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup6(getdata2xlsheet(2, 30, 2));

	}
	
	// @Test(priority = 17)
	private void issueTicket7() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup7(getdata2xlsheet(2, 30, 2));

	}
	
	@Test(priority = 17)
	private void issueTicket8() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup8(getdata2xlsheet(2, 30, 2));

	}
	
	// @Test(priority = 17)
	private void issueTicket9() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup9(getdata2xlsheet(2, 30, 2));

	}
	
	// @Test(priority = 17)
	private void issueTicket10() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup10(getdata2xlsheet(2, 30, 2));

	}

}
