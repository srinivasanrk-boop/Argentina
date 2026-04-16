package org.resizeFlow;

import java.time.Duration;

import org.classFiles.AdhocDivide;
import org.classFiles.AdhocDownSize;
import org.classFiles.AdhocFareQuotedAccept;
import org.classFiles.AdhocUpsize;
import org.classFiles.AirlineLogin;
import org.classFiles.DownsizeApprove;
import org.classFiles.Login;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoRequest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class AdhocRoundTripUpsizeDownsizeDivideAtPaymentCompletedStage extends BaseClass {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(0, 17, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}
	}

	//@Test(priority = 1)
	private void oneRoundtripRequest() throws Throwable {
		RequestRaising.AdhocRoundTrip(0, 17, 2);
	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocRoundTrip(getdata2xlsheet(0, 17, 2));
	}

	 //@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(0, 17, 2));
	}

	// @Test(priority = 4)
	private void Payment() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(0, 17, 2));

	}

	 //@Test(priority = 5)
	private void paymentApprove() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 17, 2));

	}

	//@Test(priority = 6)
	private void Upsize1() throws Throwable {

		AdhocUpsize ap = new AdhocUpsize();
		ap.adhocUpsize(getdata2xlsheet(0, 17, 2), 0, 17, 3);

	}

	// @Test(priority = 7)
	private void Upsize2() throws Throwable {

		AdhocUpsize ap = new AdhocUpsize();
		ap.adhocUpsize(getdata2xlsheet(0, 17, 2), 0, 17, 4);

	}

	 //@Test(priority = 8)
	private void downsize1() throws Throwable {

		AdhocDownSize ad = new AdhocDownSize();
		ad.adhocDownsizeFareAccept(getdata2xlsheet(0, 17, 2),0,17,7);

	}

	@Test(priority = 9)
	private void downsizeApprove1() throws Throwable {

		DownsizeApprove da = new DownsizeApprove();
		da.downsizeApprove(getdata2xlsheet(0, 17, 2));

	}

	// @Test(priority = 10)
	private void downsize2() throws Throwable {

		AdhocDownSize ad = new AdhocDownSize();
		ad.adhocDownsizeFareAccept(getdata2xlsheet(0, 17, 2),0,17,8);

	}

	// @Test(priority = 11)
	private void downsizeApprove2() throws Throwable {

		DownsizeApprove da = new DownsizeApprove();
		da.downsizeApprove(getdata2xlsheet(0, 17, 2));

	}

	@Test(priority = 12)
	private void divide1() throws Throwable {

		AdhocDivide ad = new AdhocDivide();
		ad.adhocDivide(getdata2xlsheet(0, 17, 2), 0, 17, 5);

	}

	 //@Test(priority = 13)
	private void divide2() throws Throwable {

		AdhocDivide ad = new AdhocDivide();
		ad.adhocDivide(getdata2xlsheet(0, 17, 2), 0, 17, 6);

	}

}
