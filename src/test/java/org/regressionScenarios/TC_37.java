package org.regressionScenarios;

import org.classFiles.AddPassenger;
import org.classFiles.AdhocFareQuotedAccept;
import org.classFiles.IssueTicket;
import org.classFiles.Login;
import org.classFiles.MakePayment;
import org.classFiles.PaymentApprove;
import org.classFiles.ProcessRequest;
import org.classFiles.RequestRaising;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class TC_37 extends BaseClass {
	
	@BeforeMethod
	private void tc0() throws Throwable {
		launchChrome();
		maximum();
		// devtoolopen();
		gett();
		
		
	}

	@AfterMethod
	private void tc(ITestResult ref) throws Throwable {

		String reqid = getdata2xlsheet(2, 37, 2);
		if (ITestResult.FAILURE == ref.getStatus()) {
			Failedscreenshots(reqid + ref.getName());

		} else if (ITestResult.SUCCESS == ref.getStatus()) {
			Passscreenshots(reqid + ref.getName());
		}

	}
    // Set payment value as 100% in contract
	@Test(priority = 1)
	private void oneWayRequest() throws Throwable {
		
		RequestRaising.AdhocOneWay(2, 37, 2);
	}

	@Test(priority = 2)
	private void processRequest() throws Throwable {

		ProcessRequest.AdhocOneWay(getdata2xlsheet(2, 37, 2));
	}

	@Test(priority = 3)
	private void fareAccept() throws Throwable {

		AdhocFareQuotedAccept ad = new AdhocFareQuotedAccept();
		ad.adhocfareaccept(getdata2xlsheet(2, 37, 2));

	}

	@Test(priority = 4)
	private void Payment() throws Throwable {

		MakePayment p = new MakePayment();
		p.makePayment(getdata2xlsheet(2, 37, 2));

	}

   @Test(priority = 5)
	private void paymentApprove() throws Throwable {

		PaymentApprove pa = new PaymentApprove();
		pa.paymentApprove(getdata2xlsheet(2, 37, 2));

	}

	@Test(priority = 6)
	private void addPassenger() throws Throwable, Throwable {

		AddPassenger ad = new AddPassenger();
		ad.addpartialpassenger(getdata2xlsheet(2, 37, 2));
	}

	@Test(priority = 7)
	private void issueTicket() throws Throwable, Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), getdata2xlsheet(2, 37, 2));
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebDriverWait wait = new WebDriverWait(driver, 80);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(80));

		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		//WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[@title='Click here to view the request's pnr details of"+ reqid + "']")));
		//javascriptclick(viewdetailsbtn);
		WebElement viewdetailsbtn = driver.findElement(By.xpath("//a[text()='View details']"));
		javascriptclick(viewdetailsbtn);
		mousecurserWait();
		Thread.sleep(1000);
		WebDriverWait wait1 = new WebDriverWait(driver, 10);
		screenshots(getdata2xlsheet(2, 37, 2));
		WebElement NeedToupdate = driver.findElement(By.xpath("(//p[contains(@class,'float-start padd-top-5 mar-rgt-lft-10 fnt-14')])[5]"));
		String Remainingname =  NeedToupdate.getText().trim();
		System.out.println(Remainingname);
		if (Remainingname.matches(".*\\d+.*")) {
		    System.out.println("Numbers are present in Remainingname");
		    Assert.assertTrue(false);

	}
	
}}
