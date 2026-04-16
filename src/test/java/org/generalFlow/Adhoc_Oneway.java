package org.generalFlow;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.classFiles.AddPassenger;
import org.classFiles.AdhocFareQuotedAccept;
import org.classFiles.AirlineLogin;
import org.classFiles.IssueTicket;
import org.classFiles.Login;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.json.StaticInitializerCoercer;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoReqInfoModifyReq;
import org.pojoClass.PojoRequest;
import org.rerunAutomation.RerunAutomationScripts;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class Adhoc_Oneway extends RequestRaising {

	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
		
		
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(0, 1, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}

	@Test(priority = 1)
	private void oneWayRequest() throws Throwable {
		
		RequestRaising.AdhocOneWay(0, 1, 2);
	}

	//@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocOneWay(getdata2xlsheet(0, 1, 2));
	}

	//@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(0, 1, 2));

	}

	//@Test(priority = 4)
	private void Payment() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(0, 1, 2));

	}

	//@Test(priority = 5)
	private void paymentApprove() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 1, 2));

	}

	//@Test(priority = 6)
	private void Payment2() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(0, 1, 2));

	}

	//@Test(priority = 7)
	private void paymentApprove2() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(0, 1, 2));

	}

	//@Test(priority = 8)
	private void addPassenger() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpassenger(getdata2xlsheet(0, 1, 2));
	}

	//@Test(priority = 9)
	private void issueTicket() throws Throwable, Throwable {

		IssueTicket it = new IssueTicket();
		it.issueticket(getdata2xlsheet(0, 1, 2));

	}

}
