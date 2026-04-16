package org.classFiles;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class SeriesPayment extends BaseClass {

	public void seriesGroupPayment(String reqid) throws Throwable, Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getMakepayment());
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getReqIdsearch()));
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement paymentdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@title='Click here to view the payment details of request "+reqid+"']")));
		javascriptclick(paymentdetailsbtn);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getPaymentsubmitbtn()));
		//javascriptscrolldown(pi.getPaymentsubmitbtn());
		Thread.sleep(1000);
		List<WebElement> allPnr = driver.findElements(By.xpath("//input[@type='checkbox']"));
		
	        for (int i = allPnr.size(); i <=allPnr.size() ; i--) {
	         if(i>6)
	         {
			WebElement pnr = driver.findElement(By.xpath("(//input[@type='checkbox'])[" + (i) + "]"));
			Thread.sleep(1000);
			javascriptclick(pnr);
	        }
	        }
		Thread.sleep(2000);
		javascriptclick(pi.getPaymentsubmitbtn());
		WebElement receiptnumber = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='receipt_id']")));
		sendkey(receiptnumber, "98765432");
		Thread.sleep(1000);
		WebElement paymentdate = driver.findElement(By.xpath("//input[@id='payment_received_date']"));
		javascriptclick(paymentdate);
		Thread.sleep(1000);
		// Taking current date to select payment date
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-d");
		String formattedDate = currentDate.format(formatter).trim();
		String currentdate = formattedDate.substring(8);
		Thread.sleep(1000);
		try {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2'])[1]//td//div[text()='" + currentdate + "']"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		} catch (Throwable e) {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2']//td//div[text()='" + currentdate + "'])[1]"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		}
		WebElement paynowbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='payButton']")));
		Thread.sleep(1000);
		javascriptclick(paynowbtn);
		WebElement okAcceptAlert = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']")));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));
		Thread.sleep(1000);
	

	}
	
	public void WiretransferMode(String reqid)throws Throwable, Throwable
	{
		
		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		Thread.sleep(1000);
		clicks(pi.getRequestinfo());
		Thread.sleep(1000);
		clicks(pi.getMakepayment());
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		clicks(pi.getSearchbtn());
		mousecurserWait();
		WebDriverWait wait = new WebDriverWait(driver, 40);
		WebElement paymentdetailsbtn = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        By.xpath("//a[@title='Click here to view the payment details of request " + reqid + "']") )	);
		clicks(paymentdetailsbtn);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getPaymentsubmitbtn()));
		javascriptscrolldown(pi.getPaymentsubmitbtn());
		Thread.sleep(1000);
		try {
		    WebElement allpnr = driver.findElement(By.xpath("//input[@id='selectAllPNRID']"));
		    clicks(allpnr);
		} catch (Throwable e1) {
		    System.out.println("Only 1 pnr available");
		}
		String Totalamountdue = driver.findElement(By.xpath("//td[@id='totalAmountDue']")).getText();
		System.out.println("Totalamountdue = " + Totalamountdue);
		Thread.sleep(1000);
		clicks(pi.getPaymentsubmitbtn());
		mousecurserWait();
		Thread.sleep(1000);
		WebElement bankname = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='bank_name']")));
		clicks(bankname);
		Thread.sleep(1000);
		WebElement selectbankname = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@title,'Bank of ')])[1]")));
		Thread.sleep(1000);
		clicks(selectbankname);
		Thread.sleep(2000);
		WebElement accountnumber = driver.findElement(By.xpath("//div//input[@id='account_number']"));
		javascriptsendkeys(accountnumber, "12345678");
		Thread.sleep(1000);
		WebElement paymentdate = driver.findElement(By.xpath("//div//input[@id='payment_received_date']"));
		Thread.sleep(1000);
		clicks(paymentdate);
		// Taking current date to select payment date
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-d");
		String formattedDate = currentDate.format(formatter).trim();
		String currentdate = formattedDate.substring(8);
		Thread.sleep(1000);
		try {
		    WebElement dateclick = driver.findElement(
		        By.xpath("(//table[@class='month2']//td//div[text()='" + currentdate + "'])[1]"));
		    Thread.sleep(1000);
		    clicks(dateclick);
		} catch (Throwable e) {
		    WebElement dateclick = driver.findElement(
		        By.xpath("(//table[@class='month2']//td//div[text()='" + currentdate + "'])[1]"));
		    Thread.sleep(1000);
		    clicks(dateclick);
		}
		WebElement paynowbtn = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='payButton']"))
		);
		Thread.sleep(1000);
		clicks(paynowbtn);
		mousecurserWait();
		WebElement okbtn = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']"))
		);
		Thread.sleep(1000);
		clicks(okbtn);
		Thread.sleep(1000);
		wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='okbutton']")));

	}
	
	
	public void seriesGroupPaymentForOneGroup(String reqid) throws Throwable, Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getMakepayment());
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getReqIdsearch()));
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement paymentdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@title='Click here to view the payment details of request "+reqid+"']")));
		javascriptclick(paymentdetailsbtn);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getPaymentsubmitbtn()));
		javascriptscrolldown(pi.getPaymentsubmitbtn());
		Thread.sleep(1000);
		WebElement allPnr = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
		/*for (int i = 1; i < allPnr.size() + 1; i++) {
			WebElement pnr = driver.findElement(By.xpath("(//input[@type='checkbox'])[" + i + "]"));
			Thread.sleep(1000);
			javascriptclick(pnr);
			break;
		}*/
		Thread.sleep(2000);
		javascriptclick(pi.getPaymentsubmitbtn());
		WebElement receiptnumber = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='receipt_id']")));
		sendkey(receiptnumber, "98765432");
		Thread.sleep(1000);
		WebElement paymentdate = driver.findElement(By.xpath("//input[@id='payment_received_date']"));
		javascriptclick(paymentdate);
		Thread.sleep(1000);
		// Taking current date to select payment date
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-d");
		String formattedDate = currentDate.format(formatter).trim();
		String currentdate = formattedDate.substring(8);
		Thread.sleep(1000);
		try {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2'])[1]//td//div[text()='" + currentdate + "']"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		} catch (Throwable e) {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2']//td//div[text()='" + currentdate + "'])[1]"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		}

		WebElement paynowbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='payButton']")));
		Thread.sleep(1000);
		javascriptclick(paynowbtn);
		WebElement okAcceptAlert = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']")));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));
		Thread.sleep(1000);

	}
	
	public void PaymentOverride(String reqid) throws Throwable, Throwable
	{
		implicitwaits();
		Login login = new Login();
		login.tc1();
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getMakepayment());
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getReqIdsearch()));
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement paymentdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@title='Click here to view the payment details of request "+reqid+"]")));
		javascriptclick(paymentdetailsbtn);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getPaymentsubmitbtn()));
		javascriptscrolldown(pi.getPaymentsubmitbtn());
		Thread.sleep(1000);
		List<WebElement> allPnr = driver.findElements(By.xpath("//input[@type='chec     kbox']"));
		/*for (int i = 1; i < allPnr.size() + 1; i++) {
			WebElement pnr = driver.findElement(By.xpath("(//input[@type='checkbox'])[" + i + "]"));
			Thread.sleep(1000);
			javascriptclick(pnr);
			break;
		}*/
		Thread.sleep(2000);
		javascriptclick(pi.getPaymentsubmitbtn());
		WebElement receiptnumber = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='receipt_id']")));
		sendkey(receiptnumber, "98765432");
		Thread.sleep(1000);
		WebElement paymentdate = driver.findElement(By.xpath("//input[@id='payment_received_date']"));
		javascriptclick(paymentdate);
		Thread.sleep(1000);
		// Taking current date to select payment date
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-d");
		String formattedDate = currentDate.format(formatter).trim();
		String currentdate = formattedDate.substring(8);
		Thread.sleep(1000);
		try {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2'])[1]//td//div[text()='" + currentdate + "']"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		} catch (Throwable e) {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2']//td//div[text()='" + currentdate + "'])[1]"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		}

		WebElement paynowbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='payButton']")));
		Thread.sleep(1000);
		javascriptclick(paynowbtn);
		WebElement okAcceptAlert = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']")));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));
		Thread.sleep(1000);
		
	}
	
	public void SeriesSplitPNRpayment(String reqid) throws Throwable, Throwable
	{

		implicitwaits();
		Login login = new Login();
		login.tc1();
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getMakepayment());
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getReqIdsearch()));
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement paymentdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@title='Click here to view the payment details of request "+reqid+"']")));
		javascriptclick(paymentdetailsbtn);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getPaymentsubmitbtn()));
		//javascriptscrolldown(pi.getPaymentsubmitbtn());
		Thread.sleep(1000);
		List<WebElement> allPnr = driver.findElements(By.xpath("//input[@type='checkbox']"));
		
	        for (int i = allPnr.size(); i <=allPnr.size() ; i--) {
	         if(i>6)
	         {
			WebElement pnr = driver.findElement(By.xpath("(//input[@type='checkbox'])[" + (i) + "]"));
			Thread.sleep(1000);
			javascriptclick(pnr);
	        }
	        }
		Thread.sleep(2000);
		javascriptclick(pi.getPaymentsubmitbtn());
		WebElement receiptnumber = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='receipt_id']")));
		sendkey(receiptnumber, "98765432");
		Thread.sleep(1000);
		WebElement paymentdate = driver.findElement(By.xpath("//input[@id='payment_received_date']"));
		javascriptclick(paymentdate);
		Thread.sleep(1000);
		// Taking current date to select payment date
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-d");
		String formattedDate = currentDate.format(formatter).trim();
		String currentdate = formattedDate.substring(8);
		Thread.sleep(1000);
		try {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2'])[1]//td//div[text()='" + currentdate + "']"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		} catch (Throwable e) {
			WebElement dateclick = driver
					.findElement(By.xpath("(//table[@class='month2']//td//div[text()='" + currentdate + "'])[1]"));
			Thread.sleep(1000);
			javascriptclick(dateclick);
		}
		WebElement paynowbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='payButton']")));
		Thread.sleep(1000);
		javascriptclick(paynowbtn);
		WebElement okAcceptAlert = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']")));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));
		Thread.sleep(1000);
	}

	}

