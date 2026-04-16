package org.classFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoReqInfoModifyReq;
import org.pojoClass.PojoRequest;
import org.utilities.BaseClass;

public class AdhocFareQuotedAccept extends BaseClass {

	public void adhocfareaccept(String reqid) throws Throwable {

		implicitwaits();
		Login l = new Login();
		l.tc1();
		mousecurserWait();
		PojoAirlinePolicy pa = new PojoAirlinePolicy();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		WebDriverWait wait = new WebDriverWait(driver, 70);
		wait.until(ExpectedConditions.elementToBeClickable(pr.getRequestinfo()));
		javascriptclick(pr.getRequestinfo());
		Thread.sleep(2000);
		javascriptclick(pr.getViewrequest());
		mousecurserWait();
		Thread.sleep(1000);
		WebElement Clear = driver.findElement(By.xpath("//input[@value='Clear']"));
		clicks(Clear);
		Thread.sleep(1000);
		sendkey(pr.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pr.getSearchbtn());
		mousecurserWait();
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70)); // Selenium 4 syntax
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement fareQuoteviewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[text()='View details']")));
		javascriptclick(fareQuoteviewdetailsbtn);
		Thread.sleep(1000);
		//WebElement fareQuoteicon = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Fare quoted ']")));
		//javascriptscrolltop(fareQuoteicon);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc__Fare_AcceptPage_Fare");
		Thread.sleep(500);
//		 WebElement morebtn =
//		 driver.findElement(By.xpath("//table//td//a[@id='paymentAndPassengerValidity']"));
//		 javascriptclick(morebtn);
//		 Thread.sleep(1000);
//		 screenshots(reqid + "Adhoc_Fare_AcceptPage_Validity");
//		 Thread.sleep(500);
//		 WebElement closebtn =
//		 driver.findElement(By.xpath("//button[@class='close']"));
/*//		 javascriptclick(closebtn);
		System.out.println("Total fare+Tax+SSR=" + pr.getFarequotedonewaytotalfare().getText());
		Thread.sleep(1000);
		System.out.println("Adult fare per pax+Tax+SSR=" + pr.getFarequotedonewayperpaxfare().getText());*/
		Thread.sleep(1000);
		javascriptscrolldown(pr.getFarequoatedacceptbtn());
		Thread.sleep(1000);
		javascriptclick(pr.getFarequotedagreecheckbox());
		Thread.sleep(1000);
		javascriptclick(pr.getFarequoatedacceptbtn());
		Thread.sleep(1000);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No Alert presents");
		}
		WebElement okAcceptAlert = driver.findElement(By.xpath("(//button[text()='Ok'])[1]"));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));
		
	}

	public void adhocfareacceptChildRequest(String reqid) throws Throwable {

		implicitwaits();
		Login l = new Login();
		l.tc1();
		mousecurserWait();
		PojoAirlinePolicy pa = new PojoAirlinePolicy();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		javascriptclick(pr.getRequestinfo());
		Thread.sleep(2000);
		javascriptclick(pr.getViewrequest());
		mousecurserWait();
		Thread.sleep(1000);
		WebElement Clear = driver.findElement(By.xpath("//input[@value='Clear']"));
		clicks(Clear);
		Thread.sleep(1000);
		sendkey(pr.getReqIdsearch(), reqid);
		Thread.sleep(1000);
		javascriptclick(pr.getSearchbtn());
		WebDriverWait wait = new WebDriverWait(driver, 80); 
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(80)); // Selenium 4 syntax
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebElement ViewChildRequest = driver.findElement(By.xpath("(//a[contains(text(),'View child request ')])"));
		clicks(ViewChildRequest);
		Thread.sleep(1000);
		WebElement fareQuoteviewdetailsbtn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//a[contains(@title,'Click here to view the details of request')])[2]")));
		//javascriptscrolldown(fareQuoteviewdetailsbtn);
		javascriptclick(fareQuoteviewdetailsbtn);
		Thread.sleep(1000);
		//WebElement fareQuoteicon = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Fare quoted ']")));
		//javascriptscrolltop(fareQuoteicon);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc__Fare_AcceptPage_Fare");
		Thread.sleep(500);
//		 WebElement morebtn =
//		 driver.findElement(By.xpath("//table//td//a[@id='paymentAndPassengerValidity']"));
//		 javascriptclick(morebtn);
//		 Thread.sleep(1000);
//		 screenshots(reqid + "Adhoc_Fare_AcceptPage_Validity");
//		 Thread.sleep(500);
//		 WebElement closebtn =
//		 driver.findElement(By.xpath("//button[@class='close']"));
//		 javascriptclick(closebtn);
		System.out.println("Total fare+Tax+SSR=" + pr.getFarequotedonewaytotalfare().getText());
		Thread.sleep(1000);
		System.out.println("Adult fare per pax+Tax+SSR=" + pr.getFarequotedonewayperpaxfare().getText());
		Thread.sleep(1000);
		javascriptscrolldown(pr.getFarequoatedacceptbtn());
		Thread.sleep(1000);
		javascriptclick(pr.getFarequotedagreecheckbox());
		Thread.sleep(1000);
		javascriptclick(pr.getFarequoatedacceptbtn());
		Thread.sleep(1000);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No Alert presents");
		}
		WebElement okAcceptAlert = driver.findElement(By.xpath("(//button[text()='Ok'])[1]"));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));
	}
}
