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

public class TC_SeriesMaxGroup_RT extends BaseClass  {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(2, 46, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	 @Test(priority = 1)
	private void seriesRoundTrip() throws Throwable {

		RequestRaising.SeriesRoundTrip(2, 46, 2);
	}

	 @Test(priority = 2)
	private void approve() throws Throwable {

		ProcessRequest.SeriesRoundTrip(getdata2xlsheet(2, 46, 2));

	}

	 @Test(priority = 3)
	private void accept() throws Throwable {

		SeriesFareAccept sf = new SeriesFareAccept();
		sf.seriesFareAccept(getdata2xlsheet(2, 46, 2));

	}

	@Test(priority = 4)
	private void paymentGroup1() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(2, 46, 2));

	}

	@Test(priority = 5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 46, 2));
	}

	 @Test(priority = 6)
	private void paymentGroup2() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(2, 46, 2));

	}

	 @Test(priority=7)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 46, 2));
	}

	

	// @Test(priority = 8)
	private void addPassengerGroup1() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup1(getdata2xlsheet(2, 46, 2));
	}

	// @Test(priority = 9)
	private void addPassengerGroup2() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup2(getdata2xlsheet(2, 46, 2));
	}

	// @Test(priority = 10)
	private void addPassengerGroup3() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup3(getdata2xlsheet(2, 46, 2));
	}

	// @Test(priority = 11)
	private void addPassengerGroup4() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup4(getdata2xlsheet(2, 46, 2));
	}

	// @Test(priority = 12)
	private void addPassengerGroup5() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup5(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 13)
	private void addPassengerGroup6() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup6(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 14)
	private void addPassengerGroup7() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup7(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 15)
	private void addPassengerGroup8() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup8(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 16)
	private void addPassengerGroup9() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup9(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 17)
	private void addPassengerGroup10() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup10(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 18)
	private void addPassengerGroup11() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup11(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 19)
	private void addPassengerGroup12() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup12(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 20)
	private void addPassengerGroup13() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup13(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 21)
	private void addPassengerGroup14() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup14(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority = 22)
	private void addPassengerGroup15() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup15(getdata2xlsheet(2, 46, 2));
	}
	 

	// @Test(priority = 23)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup1(getdata2xlsheet(2, 46, 2));

	}

	// @Test(priority = 24)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(2, 46, 2));

	}

	// @Test(priority = 25)
	private void issueTicket3() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup3(getdata2xlsheet(2, 46, 2));

	}

	// @Test(priority = 26)
	private void issueTicket4() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup4(getdata2xlsheet(2, 46, 2));

	}

	// @Test(priority = 27)
	private void issueTicket5() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup5(getdata2xlsheet(2, 46, 2));
	}
	 
	// @Test(priority=28)
	 private void issueTick6() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup6(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=29)
	 private void issueTick7() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup7(getdata2xlsheet(2, 46, 2));
		}
	// @Test(priority=30)
	 private void issueTick8() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup8(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=31)
	 private void issueTick9() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup9(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=32)
	 private void issueTick10() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup10(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=33)
	 private void issueTick11() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup11(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=34)
	 private void issueTick12() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup12(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=35)
	 private void issueTick13() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup13(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=36)
	 private void issueTick14() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup14(getdata2xlsheet(2, 46, 2));
		}

	// @Test(priority=37)
	 private void issueTick15() throws Throwable, Throwable {

			IssueTicket it = new IssueTicket();
			it.seriesGroup15(getdata2xlsheet(2, 46, 2));
		}

	
	
}
