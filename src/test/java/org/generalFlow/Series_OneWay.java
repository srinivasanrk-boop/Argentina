package org.generalFlow;

import java.time.Duration;
import java.util.List;

import org.classFiles.AddPassenger;
import org.classFiles.AirlineLogin;
import org.classFiles.IssueTicket;
import org.classFiles.Login;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesAddPassenger;
import org.classFiles.SeriesFareAccept;
import org.classFiles.SeriesPayment;
import org.dom4j.rule.Rule;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoReqInfoModifyReq;
import org.pojoClass.PojoRequest;
import org.pojoClass.PojoSeriesRequest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

import com.google.common.util.concurrent.Runnables;

public class Series_OneWay extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(0, 4, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	 //@Test(priority = 1)
	private void seriesOneWay() throws Throwable {

		RequestRaising.SeriesOneWay(0, 4, 2);
	}

	// @Test(priority = 2)
	private void approve() throws Throwable {

		ProcessRequest.SeriesOneWay(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 3)
	private void accept() throws Throwable {

		SeriesFareAccept sf = new SeriesFareAccept();
		sf.seriesFareAccept(getdata2xlsheet(0, 4, 2));

	}

	//@Test(priority = 4)
	private void paymentGroup1() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	//@Test(priority=5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	//@Test(priority = 6)
	private void paymentGroup2() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	//@Test(priority=7)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	//@Test(priority = 8)
	private void paymentGroup3() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	//@Test(priority = 9)
	private void paymentApprove3() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	//@Test(priority = 10)
	private void paymentGroup4() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	 //@Test(priority = 11)
	private void paymentApprove4() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	// @Test(priority = 12)
	private void paymentGroup5() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 13)
	private void paymentApprove5() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	// @Test(priority = 13)
	private void paymentGroup6() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 14)
	private void paymentApprove6() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	// @Test(priority = 15)
	private void paymentGroup7() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 16)
	private void paymentApprove7() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 4, 2));
	}

	@Test(priority = 17)
	private void addPassengerGroup1() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup1(getdata2xlsheet(0, 4, 2));
	}

	@Test(priority = 18)
	private void addPassengerGroup2() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup2(getdata2xlsheet(0, 4, 2));
	}

	@Test(priority = 19)
	private void addPassengerGroup3() throws Throwable, Throwable {
		SeriesAddPassenger ad = new SeriesAddPassenger();
		ad.addpassengergroup3(getdata2xlsheet(0, 4, 2));
	}

	//@Test(priority = 24)
	private void issueTicket1() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup1(getdata2xlsheet(0, 4, 2));

	}

	//@Test(priority = 25)
	private void issueTicket2() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup2(getdata2xlsheet(0, 4, 2));

	}

	//@Test(priority = 26)
	private void issueTicket3() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup3(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 27)
	private void issueTicket4() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup4(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 28)
	private void issueTicket5() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup5(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 29)
	private void issueTicket6() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup6(getdata2xlsheet(0, 4, 2));

	}

	// @Test(priority = 30)
	private void issueTicket7() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.seriesGroup7(getdata2xlsheet(0, 4, 2));

	}

}
