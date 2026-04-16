package org.classFiles;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class IssueTicket extends BaseClass {

	public void issueticket(String reqid) throws Throwable {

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
		sendkey(pi.getReqIdsearch(), reqid);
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
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		WebElement OK =  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		clicks(OK);
	}

	public void seriesGroup1(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		mousecurserWait();
		WebElement pnr1 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[1]")));
		javascriptclick(pnr1);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(pi.getTickettype()));
		javascriptscrolltop(pi.getTickettype());
		mousecurserWait();
		Thread.sleep(1000);
		Select sel = new Select(pi.getTickettype());
		sel.selectByVisibleText("IT");
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public void seriesGroup2(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 90);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		mousecurserWait();
		WebElement pnr2 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[2]")));
		javascriptclick(pnr2);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(pi.getTickettype()));
		javascriptscrolltop(pi.getTickettype());
		Thread.sleep(2000);
		Select sel = new Select(pi.getTickettype());
		sel.selectByVisibleText("IT");
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public void seriesGroup3(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 90);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		mousecurserWait();
		WebElement pnr3 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[3]")));
		javascriptclick(pnr3);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(pi.getTickettype()));
		javascriptscrolltop(pi.getTickettype());
		Thread.sleep(2000);
		Select sel = new Select(pi.getTickettype());
		sel.selectByVisibleText("IT");
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));


	}

	public void seriesGroup4(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); // Selenium 4 syntax
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr4 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[4]")));
		javascriptclick(pnr4);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public void seriesGroup5(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr5 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[5]")));
		javascriptclick(pnr5);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public void seriesGroup6(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr6 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[6]")));
		javascriptclick(pnr6);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public void seriesGroup7(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[7]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup8(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[8]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup9(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[9]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup10(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
	//	WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[10]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup11(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[11]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup12(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[12]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup13(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[13]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup14(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[4]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void seriesGroup15(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 90);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[contains(@title,'"+reqid+"')]")));
		javascriptclick(viewdetailsbtn);
		Thread.sleep(1000);
		WebElement pnr7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td//a[contains(@class,'link pnr-detail-show')])[5]")));
		javascriptclick(pnr7);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	public void issueticketChild(String reqid) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 80);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getViewbooking());
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(80));

		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		//WebElement viewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='searching-flights-panel']//div//a[@title='Click here to view the request's pnr details of"+ reqid + "']")));
		//javascriptclick(viewdetailsbtn);
		WebElement ViewChildRequest = driver.findElement(By.xpath("//a[contains(text(),'View child request ')]"));
		clicks(ViewChildRequest);
		Thread.sleep(1000);
		WebElement viewdetailsbtn = driver.findElement(By.xpath("(//a[text()='View details'])[2]"));
		javascriptclick(viewdetailsbtn);
		mousecurserWait();
		Thread.sleep(1000);
		WebDriverWait wait1 = new WebDriverWait(driver, 10);
		WebElement tickettype = driver.findElement(By.xpath("//select[@name='ticketType']"));
		wait.until(ExpectedConditions.elementToBeClickable(tickettype));
		javascriptscrolldown(tickettype);
		Thread.sleep(1000);
		Select sel = new Select(tickettype);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		WebElement issueticket = driver.findElement(By.xpath("//input[@value='Issue ticket']"));
		javascriptclick(issueticket);
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
	}
}
