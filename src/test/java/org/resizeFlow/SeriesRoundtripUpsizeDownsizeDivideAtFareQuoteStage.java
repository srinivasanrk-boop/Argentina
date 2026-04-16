package org.resizeFlow;

import java.time.Duration;

import org.classFiles.AirlineLogin;
import org.classFiles.DownsizeApprove;
import org.classFiles.Login;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.classFiles.SeriesDivide;
import org.classFiles.SeriesDownsize;
import org.classFiles.SeriesRTMTupsize;
import org.classFiles.SeriesUpsize;
import org.generalFlow.Series_RoundTrip;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoReqInfoModifyReq;
import org.pojoClass.PojoRequest;
import org.pojoClass.PojoSeriesRequest;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class SeriesRoundtripUpsizeDownsizeDivideAtFareQuoteStage extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(0, 20, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}
	}

	//@Test(priority = 1)
	private void seriesRoundTrip() throws Throwable {

		RequestRaising.SeriesRoundTrip(0, 20, 2);
	}

	//@Test(priority = 2)
	private void approve() throws Throwable {

		ProcessRequest.SeriesRoundTrip(getdata2xlsheet(0, 20, 2));

	}

	//@Test(priority = 3)
	private void upsize1() throws Throwable {

		SeriesRTMTupsize su = new SeriesRTMTupsize();
		su.upsizeGroup1(getdata2xlsheet(0, 20, 2), 0, 20, 3);

	}

	// @Test(priority = 4)
	private void upsize2() throws Throwable {

		SeriesRTMTupsize su = new SeriesRTMTupsize();
		su.upsizeGroup1(getdata2xlsheet(0, 20, 2), 0, 20, 4);

	}

	//@Test(priority = 5)
	private void downsize1() throws Throwable {

		SeriesDownsize sd = new SeriesDownsize();
		sd.downsizeGroup1(getdata2xlsheet(0, 20, 2), 0, 20, 7);

	}

	//@Test(priority = 6)
	private void downsize1Approve() throws Throwable {

		DownsizeApprove da = new DownsizeApprove();
		da.downsizeApprove(getdata2xlsheet(0, 20, 2));

	}

	// @Test(priority = 7)
	private void downsize2() throws Throwable {

		SeriesDownsize sd = new SeriesDownsize();
		sd.downsizeGroup1(getdata2xlsheet(0, 20, 2), 0, 20, 8);

	}

	// @Test(priority = 8)
	private void downsize2Approve() throws Throwable {

		DownsizeApprove da = new DownsizeApprove();
		da.downsizeApprove(getdata2xlsheet(0, 20, 2));

	}

	@Test(priority = 9)
	private void divide1() throws Throwable {

		SeriesDivide sd = new SeriesDivide();
		sd.seriesDivideGroup1(getdata2xlsheet(0, 20, 2), 0, 20, 5);

	}

	// @Test(priority = 10)
	private void divide2() throws Throwable {

		SeriesDivide sd = new SeriesDivide();
		sd.seriesDivideGroup1(getdata2xlsheet(0, 20, 2), 0, 20, 6);

	}

}
