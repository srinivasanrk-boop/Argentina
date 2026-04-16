package org.resizeFlow;

import java.time.Duration;

import org.classFiles.AirlineLogin;
import org.classFiles.DownsizeApprove;
import org.classFiles.Login;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesDivide;
import org.classFiles.SeriesDownsize;
import org.classFiles.SeriesDownsizeFareAccept;
import org.classFiles.SeriesFareAccept;
import org.classFiles.SeriesPayment;
import org.classFiles.SeriesRTMTupsize;
import org.classFiles.SeriesUpsize;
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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class SeriesRoundtripUpsizeDownsizeDivideAtPaymentCompletedStage extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(0, 26, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}
	}

	// @Test(priority = 1)
	private void seriesRoundtrip() throws Throwable {

		RequestRaising.SeriesRoundTrip(0, 26, 2);
	}

	// @Test(priority = 2)
	private void approve() throws Throwable {

		ProcessRequest.SeriesRoundTrip(getdata2xlsheet(0, 26, 2));

	}

	@Test(priority = 3)
	private void accept() throws Throwable {

		SeriesFareAccept sf = new SeriesFareAccept();
		sf.seriesFareAccept(getdata2xlsheet(0, 26, 2));
	}

	// @Test(priority = 4)
	private void paymentGroup1() throws Throwable {
		SeriesPayment sd = new SeriesPayment();
		sd.seriesGroupPayment(getdata2xlsheet(0, 26, 2));

	}

	// @Test(priority=5)
	private void paymentApprove1() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 26, 2));

	}

	@Test(priority = 6)
	private void upsize1() throws Throwable {

		SeriesRTMTupsize su = new SeriesRTMTupsize();
		su.upsizeGroup1(getdata2xlsheet(0, 26, 2), 0, 26, 3);

	}

	// @Test(priority = 7)
	private void upsize2() throws Throwable {

		SeriesRTMTupsize su = new SeriesRTMTupsize();
		su.upsizeGroup1(getdata2xlsheet(0, 26, 2), 0, 26, 4);

	}

	@Test(priority = 8)
	private void downsize1() throws Throwable {

		SeriesDownsizeFareAccept sd = new SeriesDownsizeFareAccept();
		sd.downsizeGroup1(getdata2xlsheet(0, 26, 2), 0, 26, 7);

	}

	// @Test(priority = 9)
	private void downsize1Approve() throws Throwable {

		DownsizeApprove da = new DownsizeApprove();
		da.downsizeApprove(getdata2xlsheet(0, 26, 2));

	}

	// @Test(priority = 10)
	private void downsize2() throws Throwable {

		SeriesDownsizeFareAccept sd = new SeriesDownsizeFareAccept();
		sd.downsizeGroup1(getdata2xlsheet(0, 26, 2), 0, 26, 8);

	}

	// @Test(priority = 11)
	private void downsize2Approve() throws Throwable {

		DownsizeApprove da = new DownsizeApprove();
		da.downsizeApprove(getdata2xlsheet(0, 26, 2));

	}

	@Test(priority = 12)
	private void divide1() throws Throwable {

		SeriesDivide sd = new SeriesDivide();
		sd.seriesDivideGroup1(getdata2xlsheet(0, 26, 2), 0, 26, 5);

	}

	// @Test(priority = 13)
	private void divide2() throws Throwable {

		SeriesDivide sd = new SeriesDivide();
		sd.seriesDivideGroup1(getdata2xlsheet(0, 26, 2), 0, 26, 6);

	}

}
